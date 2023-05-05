package com.borets.wedb.config

import com.haulmont.cuba.core.config.Config
import com.haulmont.cuba.core.config.Property
import com.haulmont.cuba.core.config.Source
import com.haulmont.cuba.core.config.SourceType
import com.haulmont.cuba.core.config.defaults.DefaultString

@Source(type = SourceType.DATABASE)
interface ProliftConfig : Config {

    @Property("wedb.prolift.uri")
    @DefaultString("https://test-api.borets.com/api/integration")
    fun getUri(): String
    fun setUri(usi: String)

    @Property("wedb.prolift.defaultApiKey")
    @DefaultString("Q5SAuxbvXybYBFecY3ECcFpC6XD6gpSF")
    fun getDefaultApiKey(): String
}