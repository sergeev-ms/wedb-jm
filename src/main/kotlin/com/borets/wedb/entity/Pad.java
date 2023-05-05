package com.borets.wedb.entity;

import com.haulmont.chile.core.annotations.NamePattern;
import com.haulmont.cuba.core.entity.BaseIntegerIdEntity;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@Table(name = "WEDB_PAD", uniqueConstraints = {
        @UniqueConstraint(name = "WEDB_PAD_UNQ", columnNames = {"NAME"})
})
@Entity(name = "wedb$Pad")
public class Pad extends BaseIntegerIdEntity {
    private static final long serialVersionUID = -3771632572501525184L;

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