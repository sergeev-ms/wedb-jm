package com.borets.wedb.entity;

import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.annotation.PostConstruct;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@JmixEntity
@Entity(name = "wedb$WellRequestEdit")
public class RequestEditWell extends RequestWell {
    private static final long serialVersionUID = -5505624343736730146L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_TO_EDIT_ID")
    protected Well wellToEdit;

    public void setWellToEdit(Well wellToEdit) {
        this.wellToEdit = wellToEdit;
    }

    public Well getWellToEdit() {
        return wellToEdit;
    }

    @PostConstruct
    protected void init() {
        super.init();
    }

    @DependsOnProperties({"wellName", "wellID"})
    @InstanceName
    public String getInstanceName() {
        return String.format("%s (%s)", wellName, wellID);
    }
}