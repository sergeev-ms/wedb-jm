package com.borets.wedb.entity;

import com.borets.addon.pn.entity.Part;
import com.haulmont.cuba.core.global.DdlGeneration;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@JmixEntity
@DdlGeneration(unmappedColumns = {"PART_ID"})
@Entity(name = "wedb_TrackingPart")
public class TrackingPart extends Tracking {
    private static final long serialVersionUID = -412332688087578282L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PART_ID")
    protected Part part;

    public Part getPart() {
        return part;
    }

    public void setPart(Part part) {
        this.part = part;
    }
}