package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.DiscriminatorValue
import javax.persistence.Entity
import javax.persistence.PrimaryKeyJoinColumn
import javax.persistence.Table

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_OTHER")
@DiscriminatorValue("1000")
@Entity(name = "wedb\$UnitOther")
open class UnitOther : Unit() {
    override val type: PartType
        get() = PartType.OTHER
    override val associatedPartClass: Class<out Part>
        get() = PartOther::class.java

    companion object {
        private const val serialVersionUID = -6581467127037883750L
    }
}