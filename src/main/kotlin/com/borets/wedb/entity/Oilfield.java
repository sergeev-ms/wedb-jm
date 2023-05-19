package com.borets.wedb.entity;

import com.haulmont.cuba.core.entity.BaseIntegerIdEntity;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@Table(name = "WEDB_OILFIELD", indexes = {
        @Index(name = "IDX_WEDB_OILFIELD_COUNTRY", columnList = "COUNTRY_ID")
}, uniqueConstraints = {
        @UniqueConstraint(name = "IDX_WEDB_OILFIELD_UNQ", columnNames = {"NAME"})
})
@Entity(name = "wedb$Oilfield")
public class Oilfield extends BaseIntegerIdEntity {
    private static final long serialVersionUID = -6208277511892094724L;

    @InstanceName
    @Column(name = "NAME")
    protected String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    protected CountryExt country;

    @Column(name = "EXTERNAL_ID")
    protected String externalId;

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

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