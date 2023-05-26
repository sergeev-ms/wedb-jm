package com.borets.wedb.entity.units;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartOther;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.units.Unit;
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