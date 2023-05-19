package com.borets.wedb.entity;

import com.haulmont.cuba.core.entity.BaseIntegerIdEntity;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@Table(name = "WEDB_DISTRICT", indexes = {
        @Index(name = "IDX_WEDB_DISTRICT_COUNTRY", columnList = "COUNTRY_ID")
}, uniqueConstraints = {
        @UniqueConstraint(name = "IDX_WEDB_DISTRICT_UNQ", columnNames = {"NAME"})
})
@Entity(name = "wedb$District")
public class District extends BaseIntegerIdEntity {
    private static final long serialVersionUID = -4126744363224726774L;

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