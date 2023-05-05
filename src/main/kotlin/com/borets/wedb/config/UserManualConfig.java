package com.borets.wedb.config;

import com.haulmont.cuba.core.config.Config;
import com.haulmont.cuba.core.config.Property;
import com.haulmont.cuba.core.config.Source;
import com.haulmont.cuba.core.config.SourceType;
import com.haulmont.cuba.core.config.type.Factory;
import com.haulmont.cuba.core.config.type.UuidTypeFactory;

import java.util.UUID;

@Source(type = SourceType.DATABASE)
public interface UserManualConfig extends Config {
    @Property("wedb.manual.ntManualFileDescriptorId")
    @Factory(factory = UuidTypeFactory.class)
    UUID getNtFileDescriptorId();

    void setNtFileDescriptorId(UUID value);

    @Property("wedb.manual.boretsKpiFileDescriptorId")
    @Factory(factory = UuidTypeFactory.class)
    UUID getBoretsKpiFileDescriptorId();

    void setBoretsKpiFileDescriptorId(UUID value);
}