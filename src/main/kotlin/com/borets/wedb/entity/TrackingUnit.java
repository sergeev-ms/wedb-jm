package com.borets.wedb.entity;

import com.borets.wedb.entity.units.Unit;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@JmixEntity
@Entity(name = "wedb_TrackingUnit")
public class TrackingUnit extends Tracking {
    private static final long serialVersionUID = 7229097215979783981L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_ID")
    protected Unit unit;

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }
}