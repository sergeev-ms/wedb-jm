package com.borets.wedb.entity.newtech;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.User;
import com.haulmont.chile.core.annotations.NamePattern;
import com.haulmont.cuba.core.entity.StandardEntity;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@Table(name = "WEDB_NTT_RESPONSIBLE")
@Entity(name = "wedb_NTTResponsible")
public class NTTResponsible extends StandardEntity {
    private static final long serialVersionUID = -7241749596720368912L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    private CountryExt country;

    @InstanceName
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID")
    private User user;

    public CountryExt getCountry() {
        return country;
    }

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}