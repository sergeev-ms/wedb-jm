package com.borets.wedb.entity

import com.borets.wedb.AppBeans
import com.borets.wedb.entity.enums.WellRequestStatus
import io.jmix.core.DataManager
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.session.SessionData
import javax.annotation.PostConstruct
import javax.persistence.*

@JmixEntity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Table(name = "WEDB_WELL_REQUEST", indexes = [
    Index(name = "IDX_WEDB_WELL_COUNTRY", columnList = "COUNTRY_ID"),
    Index(name = "IDX_WEDB_WELL_CUSTOMER", columnList = "CUSTOMER_ID"),
    Index(name = "IDX_WEDB_WELL_ON_AREA", columnList = "AREA_ID"),
    Index(name = "IDX_WEDB_WELL_ON_BASIN", columnList = "BASIN_ID"),
    Index(name = "IDX_WEDB_WELL_ON_DISTRICT", columnList = "DISTRICT_ID"),
    Index(name = "IDX_WEDB_WELL_ON_OILFIELD", columnList = "OILFIELD_ID"),
    Index(name = "IDX_WEDB_WELL_ON_PAD", columnList = "PAD_ID"),
    Index(name = "IDX_WEDB_WELL_ON_RESERVOIR", columnList = "RESERVOIR_ID"),
    Index(name = "IDX_WEDB_WELL_SERVICE_FACILITY", columnList = "SERVICE_FACILITY_ID"),
    Index(name = "IDX_WEDB_WELL_REQUEST_WELL_TO_EDIT", columnList = "WELL_TO_EDIT_ID"),
    Index(name = "IDX_WEDB_WELL_REQUEST_AUTHOR", columnList = "AUTHOR_ID")
])
@Entity(name = "wedb\$WellRequest")
open class RequestWell : WellSC() {

    @Column(name = "REQUEST_STATUS")
    private var requestStatus: Int? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AUTHOR_ID")
    var author: User? = null

    fun setRequestStatus(requestStatus: WellRequestStatus?) {
        this.requestStatus = requestStatus?.id
    }

    fun getRequestStatus(): WellRequestStatus? = requestStatus?.let { WellRequestStatus.fromId(it) }

    @PostConstruct
    protected open fun init() {
        setRequestStatus(WellRequestStatus.EDITING)
        val sessionData = AppBeans.getBean(SessionData::class.java)
        author = sessionData.getAttribute("author") as User
        val dataManager = AppBeans.getBean(DataManager::class.java)
        dataManager.load(CountryExt::class.java)
                .all()
                .optional()
                .ifPresent { country = it }
    }

}