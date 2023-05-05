package com.borets.wedb.entity;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Column;

import com.haulmont.cuba.core.entity.StandardEntity;
import com.haulmont.chile.core.annotations.NamePattern;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

@JmixEntity
@Table(name = "WEDB_DIFA_FF_UNIT")
@Entity(name = "wedb$DifaFfUnit")
public class DifaFfUnit extends StandardEntity {
    private static final long serialVersionUID = -5282467120209324990L;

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