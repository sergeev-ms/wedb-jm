package com.borets.wedb.entity;

import com.haulmont.cuba.core.entity.StandardEntity;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

@JmixEntity
@Table(name = "WEDB_CUSTOMER", indexes = {
        @Index(name = "IDX_WEDB_CUSTOMER_COUNTRY", columnList = "COUNTRY_ID")
})
@Entity(name = "wedb$Customer")
public class Customer extends StandardEntity {
    private static final long serialVersionUID = -5931456974810492213L;

    @InstanceName
    @NotNull
    @Column(name = "NAME", nullable = false)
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

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public CountryExt getCountry() {
        return country;
    }


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }


}