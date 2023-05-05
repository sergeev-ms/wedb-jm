package com.borets.wedb.entity;

import com.haulmont.chile.core.annotations.NamePattern;
import com.haulmont.cuba.core.entity.BaseUuidEntity;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@JmixEntity
@Table(name = "WEDB_COMPLETION_TOOL_TYPE")
@Entity(name = "wedb$CompletionToolType")
public class CompletionToolType extends BaseUuidEntity {
    private static final long serialVersionUID = -8600266380207921478L;

    @InstanceName
    @Column(name = "NAME")
    protected String name;


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }


}