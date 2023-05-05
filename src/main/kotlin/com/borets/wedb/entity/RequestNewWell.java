package com.borets.wedb.entity;

import com.borets.wedb.constraints.CheckWellUniqueId;
import com.borets.wedb.entity.enums.WellFieldType;
import com.haulmont.cuba.core.global.validation.groups.UiCrossFieldChecks;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.annotation.PostConstruct;
import javax.persistence.Entity;

@JmixEntity
@CheckWellUniqueId(groups = UiCrossFieldChecks.class)
@Entity(name = "wedb$WellRequestNew")
public class RequestNewWell extends RequestWell {
    private static final long serialVersionUID = 8299555089958916703L;

    @PostConstruct
    protected void init() {
        super.init();
        geologyFluid.setFieldType(WellFieldType.LAND);
    }

    @DependsOnProperties({"wellName", "wellID"})
    @InstanceName
    public String getInstanceName() {
        return String.format("%s (%s)", wellName, wellID);
    }
}