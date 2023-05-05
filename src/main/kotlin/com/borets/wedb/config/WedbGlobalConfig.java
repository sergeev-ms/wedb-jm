package com.borets.wedb.config;

import com.haulmont.cuba.core.config.Config;
import com.haulmont.cuba.core.config.Property;
import com.haulmont.cuba.core.config.Source;
import com.haulmont.cuba.core.config.SourceType;
import com.haulmont.cuba.core.config.defaults.Default;
import com.haulmont.cuba.core.config.type.Factory;
import com.haulmont.cuba.core.config.type.UuidTypeFactory;

import java.util.UUID;

@Source(type = SourceType.DATABASE)
public interface WedbGlobalConfig extends Config {
    @Default("b4484e78-79b0-621d-7979-034b19d6b447")
    @Factory(factory = UuidTypeFactory.class)
    @Property("wedb.references.manufacturers.boretsId")
    UUID getBoretsManufacturerId();
}