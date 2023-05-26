package com.borets.wedb

import org.springframework.context.ApplicationContext
import org.springframework.context.event.ContextRefreshedEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component


class AppBeans {

    companion object {
        lateinit var applicationContext: ApplicationContext

        @JvmStatic
        fun <T> getBean(beanClass: Class<T>): T {
            return applicationContext.getBean(beanClass)
        }

        @Component
        class ApplicationContextRetriever {
            @EventListener
            fun storeApplicationContext(event: ContextRefreshedEvent) {
                applicationContext = event.applicationContext
            }
        }
    }
}