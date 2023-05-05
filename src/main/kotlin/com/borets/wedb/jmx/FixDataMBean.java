package com.borets.wedb.jmx;

import org.springframework.jmx.export.annotation.ManagedOperation;
import org.springframework.jmx.export.annotation.ManagedOperationParameter;
import org.springframework.jmx.export.annotation.ManagedOperationParameters;
import org.springframework.jmx.export.annotation.ManagedResource;

@ManagedResource(description = "JMX bean for fixing data.")
public interface FixDataMBean {

    @ManagedOperation(description = "Setup unit Status for all Units in System")
    @ManagedOperationParameters({@ManagedOperationParameter(name = "systemId", description = "ID of the System"),
            @ManagedOperationParameter(name = "statusId", description = "ID of the unit`s Status: READY(10), INSTALLED(20), RUNNING(30), STOPPED(40), FAILED(50)")})
    String setupUnitStatus(String systemId, int statusId);
}