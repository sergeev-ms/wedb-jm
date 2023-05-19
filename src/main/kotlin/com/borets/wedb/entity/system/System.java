package com.borets.wedb.entity.system;

import com.borets.wedb.entity.ActivityLog;
import com.borets.wedb.entity.CompletionTool;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Well;
import com.borets.wedb.entity.activities.*;
import com.borets.wedb.entity.enums.*;
import com.haulmont.cuba.core.entity.StandardEntity;
import com.haulmont.cuba.core.entity.annotation.PublishEntityChangedEvents;
import io.jmix.core.DeletePolicy;
import io.jmix.core.entity.annotation.Listeners;
import io.jmix.core.entity.annotation.OnDelete;
import io.jmix.core.metamodel.annotation.*;

import javax.annotation.PostConstruct;
import javax.persistence.*;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@JmixEntity
@PublishEntityChangedEvents
@Listeners("wedb_SystemEntityListener")
@Table(name = "WEDB_SYSTEM", indexes = {
        @Index(name = "IDX_WEDB_SYSTEM_COUNTRY", columnList = "COUNTRY_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_PUMP_SERIES", columnList = "PUMP_SERIES_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_PUMP_FLOWRATE", columnList = "PUMP_FLOWRATE_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_PUMP_SERIES_TAPER", columnList = "PUMP_SERIES_TAPER_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_PUMP_FLOWRATE_TAPPER", columnList = "PUMP_FLOWRATE_TAPPER_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_MOTOR_SERIES", columnList = "MOTOR_SERIES_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_WELL", columnList = "WELL_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_INSTALL", columnList = "INSTALL_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_COMMISSIONING", columnList = "COMMISSIONING_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_FAILURE", columnList = "FAILURE_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_PULL", columnList = "PULL_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_OUT", columnList = "OUT_ID")
})
@Entity(name = "wedb_System")
public class System extends StandardEntity {
    @InstanceName
    @Column(name = "TITLE")
    protected String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    protected CountryExt country;

    @Column(name = "STATUS")
    protected Integer status;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_INSTALL")
    protected Date dateInstall;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_COMMISSIONING")
    protected Date dateCommissioning;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_FAILURE")
    protected Date dateFailure;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_PULL")
    protected Date datePull;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_OUT")
    protected Date dateOut;

    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    @OneToMany(mappedBy = "system")
    @OrderBy("order")
    protected List<SystemUnit> systemUnits;

    @OneToMany(mappedBy = "system")
    private Collection<Activity> activities;

    @OneToMany(mappedBy = "system")
    protected List<ActivityLog> activityLog;

    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    @OneToMany(mappedBy = "system")
    protected List<CompletionTool> completionTools;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PUMP_SERIES_ID")
    protected PumpSize pumpSeries;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PUMP_FLOWRATE_ID")
    protected PumpFlowrate pumpFlowrate;

    @Column(name = "STAGE_QNTY")
    protected Integer stageQnty;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PUMP_SERIES_TAPER_ID")
    protected PumpSize pumpSeriesTaper;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PUMP_FLOWRATE_TAPPER_ID")
    protected PumpFlowrate pumpFlowrateTapper;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MOTOR_SERIES_ID")
    protected MotorSize motorSeries;

    @Column(name = "MOTOR_TYPE", length = 10)
    protected String motorType;

    @Column(name = "TOTAL_MOTOR_POWER")
    protected Integer totalMotorPower;

    @Column(name = "TOTAL_SEPARATOR_COUNT")
    protected Integer totalSeparatorCount;

    @Column(name = "TOTAL_SEAL_COUNT")
    protected Integer totalSealCount;

    @Column(name = "CABLE_NUM_SPLICES")
    protected Integer cableNumSplices;

    @Column(name = "TYPE_")
    protected String type;

    @Column(name = "PUMP_ASSEMBLY_TYPE")
    protected String pumpAssemblyType;

    @Column(name = "SEAL_LOADING_CAPABILITY", length = 50)
    protected String sealLoadingCapability;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_ID")
    protected Well well;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "INSTALL_ID")
    protected ActivityInstall install;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COMMISSIONING_ID")
    protected ActivityCommissioning commissioning;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FAILURE_ID")
    protected ActivityFailure failure;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PULL_ID")
    protected ActivityPull pull;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OUT_ID")
    protected ActivityOut out;

    @Column(name = "FAIL_REASON")
    protected Integer failReason;

    @Column(name = "PULL_REASON")
    protected Integer pullReason;

    @Column(name = "TEST_WELL")
    private Boolean testWell = false;

    @DependsOnProperties(value = {"dateInstall", "dateCommissioning", "dateFailure", "datePull", "dateOut"})
    @JmixProperty
    @Transient
    protected SystemRunlife rl;

    @DependsOnProperties(value = {"dateInstall", "dateCommissioning", "dateFailure", "datePull"})
    @JmixProperty
    @Transient
    protected Integer crl;

    public Boolean getTestWell() {
        return testWell;
    }

    public void setTestWell(Boolean testWell) {
        this.testWell = testWell;
    }

    public List<SystemUnit> getSystemUnits() {
        return systemUnits;
    }

    public void setSystemUnits(List<SystemUnit> systemUnits) {
        this.systemUnits = systemUnits;
    }

    public void setPumpFlowrateTapper(PumpFlowrate pumpFlowrateTapper) {
        this.pumpFlowrateTapper = pumpFlowrateTapper;
    }

    public PumpFlowrate getPumpFlowrateTapper() {
        return pumpFlowrateTapper;
    }

    public void setPumpSeriesTaper(PumpSize pumpSeriesTaper) {
        this.pumpSeriesTaper = pumpSeriesTaper;
    }

    public PumpSize getPumpSeriesTaper() {
        return pumpSeriesTaper;
    }

    public void setPumpFlowrate(PumpFlowrate pumpFlowrate) {
        this.pumpFlowrate = pumpFlowrate;
    }

    public PumpFlowrate getPumpFlowrate() {
        return pumpFlowrate;
    }

    public void setPumpSeries(PumpSize pumpSeries) {
        this.pumpSeries = pumpSeries;
    }

    public PumpSize getPumpSeries() {
        return pumpSeries;
    }

    public void setMotorSeries(MotorSize motorSeries) {
        this.motorSeries = motorSeries;
    }

    public MotorSize getMotorSeries() {
        return motorSeries;
    }

    public void setType(SystemType type) {
        this.type = type == null ? null : type.getId();
    }

    public SystemType getType() {
        return type == null ? null : SystemType.fromId(type);
    }

    public MotorSealLoadCapability getSealLoadingCapability() {
        return sealLoadingCapability == null ? null : MotorSealLoadCapability.fromId(sealLoadingCapability);
    }

    public void setSealLoadingCapability(MotorSealLoadCapability sealLoadingCapability) {
        this.sealLoadingCapability = sealLoadingCapability == null ? null : sealLoadingCapability.getId();
    }

    public void setMotorType(MotorType motorType) {
        this.motorType = motorType == null ? null : motorType.getId();
    }

    public MotorType getMotorType() {
        return motorType == null ? null : MotorType.fromId(motorType);
    }

    public void setPumpAssemblyType(PumpAssemblyType pumpAssemblyType) {
        this.pumpAssemblyType = pumpAssemblyType == null ? null : pumpAssemblyType.getId();
    }

    public PumpAssemblyType getPumpAssemblyType() {
        return pumpAssemblyType == null ? null : PumpAssemblyType.fromId(pumpAssemblyType);
    }

    @DependsOnProperties(value = {"dateFailure", "datePull"})
    @JmixProperty
    public Date getDateStop() {
        return getDateFailure() != null ? getDateFailure() : getDatePull();
    }

    public Integer getCrl() {
        return crl;
    }

    public void setCrl(Integer crl) {
        this.crl = crl;
    }

    public ActivityPullReason getPullReason() {
        return pullReason == null ? null : ActivityPullReason.fromId(pullReason);
    }

    public void setPullReason(ActivityPullReason pullReason) {
        this.pullReason = pullReason == null ? null : pullReason.getId();
    }

    public ActivityFailureReason getFailReason() {
        return failReason == null ? null : ActivityFailureReason.fromId(failReason);
    }

    public void setFailReason(ActivityFailureReason failReason) {
        this.failReason = failReason == null ? null : failReason.getId();
    }

    public Well getWell() {
        return well;
    }

    public void setWell(Well well) {
        this.well = well;
    }

    public SystemRunlife getRl() {
        return rl;
    }

    public void setRl(SystemRunlife rl) {
        this.rl = rl;
    }

    public ActivityOut getOut() {
        return out;
    }

    public void setOut(ActivityOut out) {
        this.out = out;
    }

    public ActivityPull getPull() {
        return pull;
    }

    public void setPull(ActivityPull pull) {
        this.pull = pull;
    }

    public ActivityFailure getFailure() {
        return failure;
    }

    public void setFailure(ActivityFailure failure) {
        this.failure = failure;
    }

    public ActivityCommissioning getCommissioning() {
        return commissioning;
    }

    public void setCommissioning(ActivityCommissioning commissioning) {
        this.commissioning = commissioning;
    }

    public ActivityInstall getInstall() {
        return install;
    }

    public void setInstall(ActivityInstall install) {
        this.install = install;
    }

    public Date getDateOut() {
        return dateOut;
    }

    public void setDateOut(Date dateOut) {
        this.dateOut = dateOut;
    }

    public List<CompletionTool> getCompletionTools() {
        return completionTools;
    }

    public void setCompletionTools(List<CompletionTool> completionTools) {
        this.completionTools = completionTools;
    }

    public List<ActivityLog> getActivityLog() {
        return activityLog;
    }

    public void setActivityLog(List<ActivityLog> activityLog) {
        this.activityLog = activityLog;
    }

    public CountryExt getCountry() {
        return country;
    }

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public Date getDatePull() {
        return datePull;
    }

    public void setDatePull(Date datePull) {
        this.datePull = datePull;
    }

    public Date getDateFailure() {
        return dateFailure;
    }

    public void setDateFailure(Date dateFailure) {
        this.dateFailure = dateFailure;
    }

    public Date getDateCommissioning() {
        return dateCommissioning;
    }

    public void setDateCommissioning(Date dateCommissioning) {
        this.dateCommissioning = dateCommissioning;
    }

    public Date getDateInstall() {
        return dateInstall;
    }

    public void setDateInstall(Date dateInstall) {
        this.dateInstall = dateInstall;
    }

    @PostConstruct
    protected void init() {
        setTotalSealCount(0);
        setTotalSeparatorCount(0);
        setCableNumSplices(0);
        setStatus(SystemStatus.READY);
    }


    public SystemStatus getStatus() {
        return status == null ? null : SystemStatus.fromId(status);
    }

    public void setStatus(SystemStatus status) {
        this.status = status == null ? null : status.getId();
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public Integer getStageQnty() {
        return stageQnty;
    }

    public void setStageQnty(Integer stageQnty) {
        this.stageQnty = stageQnty;
    }

    public Integer getTotalMotorPower() {
        return totalMotorPower;
    }

    public void setTotalMotorPower(Integer totalMotorPower) {
        this.totalMotorPower = totalMotorPower;
    }

    public Integer getTotalSeparatorCount() {
        return totalSeparatorCount;
    }

    public void setTotalSeparatorCount(Integer totalSeparatorCount) {
        this.totalSeparatorCount = totalSeparatorCount;
    }

    public Integer getTotalSealCount() {
        return totalSealCount;
    }

    public void setTotalSealCount(Integer totalSealCount) {
        this.totalSealCount = totalSealCount;
    }

    public Integer getCableNumSplices() {
        return cableNumSplices;
    }

    public void setCableNumSplices(Integer cableNumSplices) {
        this.cableNumSplices = cableNumSplices;
    }

    public Collection<Activity> getActivities() {
        return activities;
    }

    public void setActivities(Collection<Activity> activities) {
        this.activities = activities;
    }

}