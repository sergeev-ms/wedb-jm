package com.borets.wedb.entity;

import com.borets.wedb.entity.activities.ActivityInstall;
import com.borets.wedb.entity.enums.WellStatus;
import com.haulmont.cuba.core.entity.SoftDelete;
import com.haulmont.cuba.core.entity.Updatable;
import com.haulmont.cuba.core.entity.Versioned;
import io.jmix.core.annotation.DeletedBy;
import io.jmix.core.annotation.DeletedDate;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import javax.annotation.PostConstruct;
import javax.persistence.*;
import java.util.Date;
import java.util.List;
import java.util.Map;

@JmixEntity
@Table(name = "WEDB_WELL", indexes = {
        @Index(name = "IDX_WEDB_WELL_COUNTRY", columnList = "COUNTRY_ID"),
        @Index(name = "IDX_WEDB_WELL_CUSTOMER", columnList = "CUSTOMER_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_AREA", columnList = "AREA_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_BASIN", columnList = "BASIN_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_DISTRICT", columnList = "DISTRICT_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_OILFIELD", columnList = "OILFIELD_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_PAD", columnList = "PAD_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_RESERVOIR", columnList = "RESERVOIR_ID"),
        @Index(name = "IDX_WEDB_WELL_SERVICE_FACILITY", columnList = "SERVICE_FACILITY_ID"),
})
@Entity(name = "wedb$Well")
public class Well extends WellSC implements Versioned, SoftDelete, Updatable {
    private static final long serialVersionUID = -8502437265782840040L;

    private static final Map<WellStatus, String> wellStatusMarkerMap = Map.of(
            WellStatus.READY, "VAADIN/images/marker-dot-grey-25.png",
            WellStatus.INSTALLED, "VAADIN/images/marker-dot-yellow-25.png",
            WellStatus.RUNNING, "VAADIN/images/marker-dot-green-25.png",
            WellStatus.OUT, "VAADIN/images/marker-dot-purple-25.png");

    @OrderBy("activityDate DESC, createTs DESC")
    @OneToMany(mappedBy = "well")
    protected List<ActivityLog> activityLog;

    @OneToMany(mappedBy = "well")
    protected List<ActivityInstall> installs;

    @Column(name = "STATUS")
    protected Integer status;


    @Column(name = "EXTERNAL_ID")
    protected String externalId;

    @Version
    @Column(name = "VERSION", nullable = false)
    protected Integer version;

    @LastModifiedDate
    @Column(name = "UPDATE_TS")
    protected Date updateTs;

    @LastModifiedBy
    @Column(name = "UPDATED_BY", length = 50)
    protected String updatedBy;

    @DeletedDate
    @Column(name = "DELETE_TS")
    protected Date deleteTs;

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    protected String deletedBy;

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }


    public void setInstalls(List<ActivityInstall> installs) {
        this.installs = installs;
    }

    public List<ActivityInstall> getInstalls() {
        return installs;
    }


    @Override
    public Boolean isDeleted() {
        return deleteTs != null;
    }


    @Override
    public void setVersion(Integer version) {
        this.version = version;
    }

    @Override
    public Integer getVersion() {
        return version;
    }

    @Override
    public void setUpdateTs(Date updateTs) {
        this.updateTs = updateTs;
    }

    @Override
    public Date getUpdateTs() {
        return updateTs;
    }

    @Override
    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    @Override
    public String getUpdatedBy() {
        return updatedBy;
    }

    @Override
    public void setDeleteTs(Date deleteTs) {
        this.deleteTs = deleteTs;
    }

    @Override
    public Date getDeleteTs() {
        return deleteTs;
    }

    @Override
    public void setDeletedBy(String deletedBy) {
        this.deletedBy = deletedBy;
    }

    @Override
    public String getDeletedBy() {
        return deletedBy;
    }


    public void setStatus(WellStatus status) {
        this.status = status == null ? null : status.getId();
    }

    public WellStatus getStatus() {
        return status == null ? null : WellStatus.fromId(status);
    }


    public void setActivityLog(List<ActivityLog> activityLog) {
        this.activityLog = activityLog;
    }

    public List<ActivityLog> getActivityLog() {
        return activityLog;
    }

    @PostConstruct
    protected void init() {
        setStatus(WellStatus.READY);
    }

    @Override
    public String getGeoMarkerPath() {
        return wellStatusMarkerMap.get(this.getStatus());
    }


    public static List<String> getAttributeNamesToCopy() {
        return List.of("wellID", "country", "customer", "serviceFacility", "area", "district",
                "basin", "oilfield", "reservoir", "pad", "wellName", "wellCoordinateLatitude",
                "wellCoordinateLongitude", "isGeoApprox", "removalDate", "removalReason");
    }

    @DependsOnProperties({"wellName", "wellID"})
    @InstanceName
    public String getInstanceName() {
        return String.format("%s (%s)", wellName, wellID);
    }
}