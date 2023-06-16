package com.borets.wedb.jmx

import com.borets.wedb.entity.enums.UnitStatus.Companion.fromId
import com.borets.wedb.entity.system.System
import com.borets.wedb.entity.system.SystemUnit
import io.jmix.core.DataManager
import io.jmix.core.SaveContext
import io.jmix.core.security.Authenticated
import org.springframework.stereotype.Component
import java.util.*
import javax.inject.Inject

@Component("wedb_FixData")
open class FixData : FixDataMBean {
    @Inject
    private lateinit var dataManager: DataManager
    @Authenticated
    override fun setupUnitStatus(systemId: String, statusId: Int): String {
        val uuid = UUID.fromString(systemId)
        val system = dataManager.load(System::class.java)
                .id(uuid)
                .fetchPlan { it.add("systemUnits") { systemUnitVb ->
                    systemUnitVb.add("unit") { unitVb -> unitVb.add("status") }}}
                .optional()
                .orElse(null) ?: return "Can`t find System with id $systemId"
        val cc = SaveContext()
        system.systemUnits
                .map(SystemUnit::unit)
                .forEach {
                    it!!.setStatus(fromId(statusId))
                    cc.saving(it)
                }
        val entities = dataManager.save(cc)
        return entities.joinToString("\n") { Objects.toString(it) }
    }
}