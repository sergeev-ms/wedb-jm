package com.borets.wedb.listener.detach

import com.borets.wedb.core.beans.CalculateRunlifeBean
import com.borets.wedb.entity.system.System
import io.jmix.core.event.EntityLoadingEvent
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component

@Component(SystemEntityListener.NAME)
open class SystemEntityListener {
    @Autowired
    lateinit var calculateRunlifeBean: CalculateRunlifeBean

    private val disableAutoCalcAttribute = ThreadLocal<Boolean>()


    @EventListener
    open fun onSystemLoading(event: EntityLoadingEvent<System>) {
        if (disableAutoCalcAttribute.get() != true) {
            event.entity.crl = calculateRunlifeBean.getCurrentRunlife(event.entity)
        }
    }

    fun setDisableAutoCalcAttribute(disableAutoCalculation: Boolean) {
        disableAutoCalcAttribute.set(disableAutoCalculation)
    }

    companion object {
        const val NAME = "wedb_SystemEntityListener"
    }
}