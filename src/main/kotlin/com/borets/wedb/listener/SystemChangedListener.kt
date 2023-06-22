package com.borets.wedb.listener

import com.borets.wedb.entity.system.System
import com.borets.wedb.entity.system.SystemUnit
import com.borets.wedb.entity.units.*
import io.jmix.core.DataManager
import io.jmix.core.event.EntityChangedEvent
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import org.springframework.transaction.event.TransactionPhase
import org.springframework.transaction.event.TransactionalEventListener
import java.util.*
import javax.inject.Inject

@Component("wedb_SystemChangedListener")
open class SystemChangedListener {
    @Inject
    lateinit var dataManager: DataManager


    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    open fun beforeCommit(event: EntityChangedEvent<System>) {
        log.info("System:beforeCommit {} _started_ for {}", event.type.name, event.entityId)

        val system = dataManager.load(event.entityId)
                .fetchPlan("system-with-units-view")
                .optional()
                .orElse(null)
        if (system == null) {
            log.error("System with id {} is null", event.entityId.value)
            return
        }
        @Suppress("WHEN_ENUM_CAN_BE_NULL_IN_JAVA")
        when (event.type) {
            EntityChangedEvent.Type.DELETED -> return
            EntityChangedEvent.Type.CREATED, EntityChangedEvent.Type.UPDATED -> setupCalculatedAttributes(system)
        }
        dataManager.save(system)
        log.info("System:beforeCommit {} _finished_ for {}", event.type.name, event.entityId)
    }

    private fun setupCalculatedAttributes(entity: System) {
        val units = entity.systemUnits
                .map(SystemUnit::unit)
                .toList()
        if (units.isEmpty()) return
        val motorList = units.filterIsInstance<UnitMotor>()
                .map { dataManager.load(UnitMotor::class.java)
                        .id(it.id)
                        .fetchPlan("unitChangedListener-view")
                        .one() }
                .toList()
        val pumpList = units.filterIsInstance<UnitPump>()
                .map { dataManager.load(UnitPump::class.java)
                        .id(it.id)
                        .fetchPlan("unitChangedListener-view")
                        .one() }
                .toList()
        val gsList = units.filterIsInstance<UnitGS>().toList()
        val motorSealList = units.filterIsInstance<UnitMotorSeal>()
                .map { dataManager.load(UnitMotorSeal::class.java)
                        .id(it.id)
                        .fetchPlan("unitChangedListener-view")
                        .one() }
                .toList()
        val cableList = units.filterIsInstance<UnitCable>()
                .map { dataManager.load(UnitCable::class.java)
                        .id(it.id)
                        .fetchPlan("unitChangedListener-view")
                        .one() }
                .toList()
        if (pumpList.isNotEmpty()) {
            entity.stageQnty = getStageCount(pumpList)
            setupFlowRates(entity, pumpList)
            pumpList.firstNotNullOfOrNull { it.getSystemType() }?.let { entity.setType(it) }
            pumpList.firstNotNullOfOrNull { it.getAssemblyType() }?.let { entity.setPumpAssemblyType(it) }
        }
        if (motorList.isNotEmpty()) {
            entity.motorSeries = motorList.firstNotNullOfOrNull { it.unitSize }
            entity.totalMotorPower = getTotalMotorPower(motorList)
            motorList.firstNotNullOfOrNull { it.getMotorType() }
                    ?.let { entity.setMotorType(it) }
        }
        if (gsList.isNotEmpty())
            entity.totalSeparatorCount = gsList.size
        if (motorSealList.isNotEmpty()) {
            entity.totalSealCount = motorSealList.size
            motorSealList.firstNotNullOfOrNull { it.getCapability() }
                    ?.let { entity.setSealLoadingCapability(it) }
        }
        if (cableList.isNotEmpty())
            setTotalNumberOfSplices(entity, cableList)
    }

    private fun setTotalNumberOfSplices(entity: System, cableList: List<UnitCable>) {
        val sum = cableList.sumOf { it.cableNumOfSplices ?: 0 }
        entity.cableNumSplices = sum + cableList.size - 1
    }

    private fun getTotalMotorPower(motorList: List<UnitMotor>): Int {
        return motorList.sumOf { unit: UnitMotor ->
            var motorPower = 0
            var power = unit.unitPower
            val matches: Boolean
            if (power != null) {
                power = power.trim { it <= ' ' }.uppercase(Locale.getDefault()).replace("\\s+".toRegex(), "")
                matches = power.matches("(\\d*)(HP)|\\d".toRegex())
                if (matches) {
                    try {
                        motorPower = power.replace("HP", "").toInt()
                    } catch (e: NumberFormatException) {
                        log.error("Error while getting Motor power")
                        log.debug(e.stackTraceToString())
                    }
                }
            }
            motorPower
        }
    }

    private fun setupFlowRates(entity: System, pumpList: List<UnitPump>) {
        val pumps = pumpList.filter { it.flowrate != null }
                .sortedBy { it.flowrate!!.value }
                .toList()

        pumps.firstOrNull()?.let {
            entity.pumpFlowrate = it.flowrate
            entity.pumpSeries = it.unitSize
        }

        pumps.lastOrNull()?.let {
            entity.pumpFlowrateTapper = it.flowrate
            entity.pumpSeriesTaper = it.unitSize
        }
    }

    private fun getStageCount(pumpList: List<UnitPump>): Int {
        return pumpList.sumOf { pump ->
            var stg = 0
            pump.stageCount?.let { stageCountString ->
                val unitStageCount = stageCountString.trim()
                        .uppercase(Locale.getDefault())
                        .replace("\\s+".toRegex(), "")
                val matches = unitStageCount.matches("(\\d+)(STG)|\\d+".toRegex())
                if (matches)
                    try {
                        stg = unitStageCount.replace("STG", "").toInt()
                    } catch (e: NumberFormatException) {
                        log.error("Error while getting Pump stages")
                        log.debug(e.stackTraceToString())
                    }
            }
            return@sumOf stg
        }
    }

    companion object {
        private val log = LoggerFactory.getLogger(SystemChangedListener::class.java)
    }
}