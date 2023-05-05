package com.borets.wedb.entity.units;

import com.borets.addon.pn.entity.Part;
import com.borets.addon.pn.entity.PartOther;
import com.borets.addon.pn.entity.PartType;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_OTHER")
@DiscriminatorValue("1000")
@Entity(name = "wedb$UnitOther")
public class UnitOther extends Unit {
    private static final long serialVersionUID = -6581467127037883750L;

    @Override
    protected PartType getType() {
        return PartType.OTHER;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartOther.class;
    }
}