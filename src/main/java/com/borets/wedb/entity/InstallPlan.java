package com.borets.wedb.entity;

import com.borets.wedb.entity.activities.ActivityInstall;
import com.borets.wedb.entity.enums.InstallPlanStatus;
import com.borets.wedb.entity.enums.InstallTypePlan;
import com.borets.wedb.entity.enums.UnitDriveType;
import com.haulmont.cuba.core.entity.StandardEntity;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;
import java.util.Date;

@JmixEntity
@Table(name = "WEDB_INSTALL_PLAN", indexes = {
        @Index(name = "IDX_WEDB_INSTALL_PLAN_WELL", columnList = "WELL_ID"),
        @Index(name = "IDX_WEDB_INSTALL_PLAN_OILFIELD", columnList = "OILFIELD_ID"),
        @Index(name = "IDX_WEDB_INSTALL_PLAN_CUSTOMER", columnList = "CUSTOMER_ID"),
        @Index(name = "IDX_WEDB_INSTALL_PLAN_INSTALL", columnList = "INSTALL_ID")
})
@Entity(name = "wedb_InstallPlan")
public class InstallPlan extends StandardEntity {
    @Column(name = "NAME")
    protected String name;

    @Column(name = "IS_ALL_DAY")
    protected Boolean isAllDay = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_ID")
    protected Well well;

    @Column(name = "WELL_NAME")
    protected String wellName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OILFIELD_ID")
    protected com.borets.wedb.entity.Oilfield oilfield;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID")
    private com.borets.wedb.entity.Customer customer;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "START_DATE")
    protected Date startDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "END_DATE")
    protected Date endDate;

    @Column(name = "INSTALL_TYPE")
    protected Integer installType = InstallTypePlan.DOWNHOLE.getId();

    @Column(name = "DRIVE_TYPE")
    protected Integer driveType;

    @Column(name = "STATUS")
    protected Integer status = InstallPlanStatus.DESIGN_IN_PROGRESS.getId();

    @Column(name = "STYLE_NAME")
    protected String styleName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "INSTALL_ID")
    protected ActivityInstall install;

    @Column(name = "HOIST")
    protected String hoist;

    public com.borets.wedb.entity.Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public com.borets.wedb.entity.Oilfield getOilfield() {
        return oilfield;
    }

    public void setOilfield(Oilfield oilfield) {
        this.oilfield = oilfield;
    }

    public String getWellName() {
        return wellName;
    }

    public void setWellName(String wellName) {
        this.wellName = wellName;
    }

    public String getHoist() {
        return hoist;
    }

    public void setHoist(String hoist) {
        this.hoist = hoist;
    }

    public ActivityInstall getInstall() {
        return install;
    }

    public void setInstall(ActivityInstall install) {
        this.install = install;
    }

    public String getStyleName() {
        return styleName;
    }

    public void setStyleName(String styleName) {
        this.styleName = styleName;
    }

    public InstallPlanStatus getStatus() {
        return status == null ? null : InstallPlanStatus.fromId(status);
    }

    public void setStatus(InstallPlanStatus status) {
        this.status = status == null ? null : status.getId();
    }

    public UnitDriveType getDriveType() {
        return driveType == null ? null : UnitDriveType.fromId(driveType);
    }

    public void setDriveType(UnitDriveType driveType) {
        this.driveType = driveType == null ? null : driveType.getId();
    }

    public InstallTypePlan getInstallType() {
        return installType == null ? null : InstallTypePlan.fromId(installType);
    }

    public void setInstallType(InstallTypePlan installType) {
        this.installType = installType == null ? null : installType.getId();
    }

    public Boolean getIsAllDay() {
        return isAllDay;
    }

    public void setIsAllDay(Boolean isAllDay) {
        this.isAllDay = isAllDay;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Well getWell() {
        return well;
    }

    public void setWell(Well well) {
        this.well = well;
    }

    @DependsOnProperties({"well", "startDate"})
    @InstanceName
    public String getInstanceName() {
        return String.format("%s (%s)", well, startDate);
    }
}