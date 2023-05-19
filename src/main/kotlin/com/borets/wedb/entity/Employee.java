package com.borets.wedb.entity;

import com.haulmont.cuba.core.entity.StandardEntity;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@Table(name = "WEDB_EMPLOYEE", indexes = {
        @Index(name = "IDX_WEDB_EMPLOYEE_COUNTRY", columnList = "COUNTRY_ID"),
        @Index(name = "IDX_WEDB_EMPLOYEE_USER", columnList = "USER_ID")
})
@Entity(name = "wedb$Employee")
public class Employee extends StandardEntity {
    private static final long serialVersionUID = -6116151616359264001L;

    @InstanceName
    @Column(name = "NAME")
    protected String name;

    @Column(name = "FIRST_NAME")
    protected String firstName;

    @Column(name = "LAST_NAME")
    protected String lastName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    protected CountryExt country;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID")
    protected User user;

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

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }


}