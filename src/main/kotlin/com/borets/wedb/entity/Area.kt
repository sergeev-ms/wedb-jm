package com.borets.wedb.entity

import com.borets.wedb.entity.enums.AreaBranchUS
import com.haulmont.cuba.core.entity.BaseIntegerIdEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_AREA", indexes = [
    Index(name = "IDX_WEDB_AREA_COUNTRY", columnList = "COUNTRY_ID"),
    Index(name = "IDX_WEDB_AREA_SERVICE_FACILITY", columnList = "SERVICE_FACILITY_ID"),
    Index(name = "IDX_WEDB_AREA_UNQ", columnList = "NAME", unique = true)])
@Entity(name = "wedb\$Area")
class Area : BaseIntegerIdEntity() {
    @InstanceName
    @Column(name = "NAME")
    var name: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SERVICE_FACILITY_ID")
    var serviceFacility: ServiceFacility? = null

    @Column(name = "BRANCH")
    private var branch: Int? = null

    fun getBranch(): AreaBranchUS? = branch?.let { AreaBranchUS.fromId(branch!!) }

    fun setBranch(branch: AreaBranchUS?) {
        this.branch = branch?.id
    }

    companion object {
        private const val serialVersionUID = -4054012565220099819L
    }
}