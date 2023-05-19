package com.borets.wedb.entity;

import com.haulmont.cuba.core.entity.BaseIntegerIdEntity;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@Table(name = "WEDB_RESERVOIR", indexes = {
        @Index(name = "IDX_WEDB_RESERVOIR_COUNTRY", columnList = "COUNTRY_ID")
}, uniqueConstraints = {
        @UniqueConstraint(name = "IDX_WEDB_RESERVOIR_UNQ", columnNames = {"NAME"})
})
@Entity(name = "wedb$Reservoir")
public class Reservoir extends BaseIntegerIdEntity {
    private static final long serialVersionUID = 8592927462372144624L;

    @InstanceName
    @Column(name = "NAME")
    protected String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    protected CountryExt country;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public CountryExt getCountry() {
        return country;
    }


}