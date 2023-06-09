package com.borets.wedb

import io.jmix.core.JmixModules
import io.jmix.core.Resources
import io.jmix.data.impl.JmixEntityManagerFactoryBean
import io.jmix.data.impl.JmixTransactionManager
import io.jmix.data.persistence.DbmsSpecifics
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.orm.jpa.JpaTransactionManager
import org.springframework.orm.jpa.JpaVendorAdapter
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean
import javax.persistence.EntityManagerFactory
import javax.sql.DataSource

@Configuration
open class UtilityStoreConfiguration {
    @Bean
    @ConfigurationProperties("utility.datasource")
    open fun utilityDataSourceProperties(): DataSourceProperties {
        return DataSourceProperties()
    }

    @Bean
    @ConfigurationProperties(prefix = "utility.datasource.hikari")
    open fun utilityDataSource(@Qualifier("utilityDataSourceProperties") properties: DataSourceProperties): DataSource {
        return properties.initializeDataSourceBuilder().build()
    }

    @Bean
    open fun utilityEntityManagerFactory(
            @Qualifier("utilityDataSource") dataSource: DataSource,
            jpaVendorAdapter: JpaVendorAdapter,
            dbmsSpecifics: DbmsSpecifics,
            jmixModules: JmixModules,
            resources: Resources
    ): LocalContainerEntityManagerFactoryBean {
        return JmixEntityManagerFactoryBean("utility", dataSource, jpaVendorAdapter, dbmsSpecifics,
                jmixModules, resources)
    }

    @Bean
    open fun utilityTransactionManager(@Qualifier("utilityEntityManagerFactory") entityManagerFactory: EntityManagerFactory):
            JpaTransactionManager {
        return JmixTransactionManager("utility", entityManagerFactory)
    }
}
