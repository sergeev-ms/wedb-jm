package com.borets.wedb.entity;

import com.borets.wedb.entity.enums.AreaBranchUS;
import com.haulmont.cuba.core.entity.BaseIntegerIdEntity;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@Table(name = "WEDB_AREA", indexes = {
        @Index(name = "IDX_WEDB_AREA_COUNTRY", columnList = "COUNTRY_ID"),
        @Index(name = "IDX_WEDB_AREA_SERVICE_FACILITY", columnList = "SERVICE_FACILITY_ID")
}, uniqueConstraints = {
        @UniqueConstraint(name = "IDX_WEDB_AREA_UNQ", columnNames = {"NAME"})
})
@Entity(name = "wedb$Area")
public class Area extends BaseIntegerIdEntity {
    private static final long serialVersionUID = -4054012565220099819L;

    @InstanceName
    @Column(name = "NAME")
    protected String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    protected CountryExt country;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SERVICE_FACILITY_ID")
    protected ServiceFacility serviceFacility;

    @Column(name = "BRANCH")
    protected Integer branch;

    public ServiceFacility getServiceFacility() {
        return serviceFacility;
    }

    public void setServiceFacility(ServiceFacility serviceFacility) {
        this.serviceFacility = serviceFacility;
    }

    public void setBranch(AreaBranchUS branch) {
        this.branch = branch == null ? null : branch.getId();
    }

    public AreaBranchUS getBranch() {
        return branch == null ? null : AreaBranchUS.fromId(branch);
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