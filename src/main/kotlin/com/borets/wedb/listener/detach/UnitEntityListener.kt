package com.borets.wedb.listener.detach

import com.borets.wedb.core.beans.CalculateRunlifeBean
import com.borets.wedb.entity.system.SystemUnit
import com.borets.wedb.entity.units.Unit
import io.jmix.core.EntityStates
import io.jmix.core.FetchPlanBuilder
import io.jmix.core.FetchPlans
import io.jmix.core.event.EntityLoadingEvent
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component
import java.util.*

@Component(UnitEntityListener.NAME)
open class UnitEntityListener {
    @Autowired
    lateinit var entityStates: EntityStates
    @Autowired
    lateinit var fetchPlans: FetchPlans
    @Autowired
    lateinit var calculateRunlifeBean: CalculateRunlifeBean

    private val calculateTransient = ThreadLocal<Boolean>()

    @EventListener
    open fun <T : Unit> onUnitLoading(event: EntityLoadingEvent<T>) {
        if (calculateTransient.get() == false) return
        val unit = event.entity

        val fpOwner = fetchPlans.builder(Unit::class.java)
                .add("systemUnits") { vbSu ->
                    vbSu.add("owner")
                            .add("system") { vbS ->
                                vbS.add("dateInstall")
                            }
                }
                .build()

        if (entityStates.isLoadedWithFetchPlan(unit, fpOwner)) {
            unit.systemUnits.sortedBy { it.system!!.dateInstall }.reversed()
                    .firstNotNullOfOrNull { it.getOwner() }
                    ?.let { unit.setOwn(it) }

        }

        val fpCondition = fetchPlans.builder(Unit::class.java)
                .add("systemUnits") { vbSu ->
                    vbSu.add("condition")
                            .add("system") { vbS: FetchPlanBuilder ->
                                vbS.add("dateInstall") }
                }
                .build()

        if (entityStates.isLoadedWithFetchPlan(unit, fpCondition)) {
            unit.systemUnits
                    .sortedBy { it.system!!.dateInstall }.reversed()
                    .firstNotNullOfOrNull { it.getCondition() }
                    ?.let { unit.setUnitCondition(it) }

        }

        val fpRl = fetchPlans.builder(Unit::class.java)
                .add("systemUnits") { vbSu ->
                    vbSu.add("system") { vbS ->
                        vbS.addAll("dateInstall", "crl") }
                }
                .build()

        if (entityStates.isLoadedWithFetchPlan(unit, fpRl)) {
            val rlSum = unit.systemUnits
                    .mapNotNull(SystemUnit::system)
                    .sumOf { calculateRunlifeBean.getCurrentRunlife(it) }
            unit.runlife = rlSum
        }
    }

    fun setCalculateTransient(calculateTransient: Boolean) {
        this.calculateTransient.set(calculateTransient)
    }

    companion object {
        const val NAME = "wedb_UnitEntityListener"
    }
}