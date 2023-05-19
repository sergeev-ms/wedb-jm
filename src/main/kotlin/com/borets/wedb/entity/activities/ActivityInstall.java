package com.borets.wedb.entity.activities;

import com.borets.wedb.constraints.CheckActivityContractDate;
import com.borets.wedb.constraints.CheckActivityInstallUnits;
import com.borets.wedb.entity.Employee;
import com.borets.wedb.entity.WellGeologyFluid;
import com.borets.wedb.entity.enums.*;
import com.borets.wedb.entity.system.System;
import com.haulmont.cuba.core.global.UserSessionSource;
import io.jmix.core.DataManager;
import io.jmix.core.DeletePolicy;
import io.jmix.core.entity.annotation.OnDelete;
import io.jmix.core.metamodel.annotation.*;
import io.jmix.core.security.UserRepository;
import io.jmix.core.validation.group.UiCrossFieldChecks;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@JmixEntity
@CheckActivityInstallUnits(groups = UiCrossFieldChecks.class)
@CheckActivityContractDate(groups = UiCrossFieldChecks.class)
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_INSTALL", indexes = {
        @Index(name = "IDX_WEDB_ACTIVITY_INSTALL_FS_TECHNICIAN", columnList = "FS_TECHNICIAN_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_INSTALL_SPOOLER_TECHNICIAN", columnList = "SPOOLER_TECHNICIAN_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_INSTALL_APP_ENGINEER", columnList = "APP_ENGINEER_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_INSTALL_GEOLOGY_FLUID", columnList = "GEOLOGY_FLUID_ID")
})
@Entity(name = "wedb$ActivityInstall")
public class ActivityInstall extends Activity {
    private static final long serialVersionUID = -8667680131583129727L;

    @JmixProperty
    @PropertyDatatype("Length")
    @Column(name = "SETTING_DEPTH")
    protected BigDecimal settingDepth;

    @Column(name = "DEVIATION_SETTING_DEPTH")
    protected String deviationSettingDepth;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FS_TECHNICIAN_ID")
    protected Employee fsTechnician;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SPOOLER_TECHNICIAN_ID")
    protected Employee spoolerTechnician;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "APP_ENGINEER_ID")
    protected Employee appEngineer;

    @NumberFormat(pattern = "######################")
    @Column(name = "TARGET_RUNLIFE")
    protected Integer targetRunLife;

    @Column(name = "SYSTEM_TYPE")
    protected Integer systemType;

    @Column(name = "COMPLETION")
    protected Integer completion;

    @NumberFormat(pattern = "0.##", decimalSeparator = ".")
    @Column(name = "NPT", precision = 19, scale = 2)
    protected BigDecimal npt;

    @JoinColumn(name = "GEOLOGY_FLUID_ID")
    @OneToOne(fetch = FetchType.LAZY)
    @OnDelete(DeletePolicy.CASCADE)
    @Composition
    protected WellGeologyFluid geologyFluid;

    @NumberFormat(pattern = "0")
    @Column(name = "CURRENT_RUNLIFE")
    protected Integer currentRunlife;

    @Column(name = "IS_RUNNING")
    protected Boolean isRunning = false;

    @OneToMany(mappedBy = "rootActivity")
    protected List<ActivityCommissioning> commissionings;

    @OneToMany(mappedBy = "rootActivity")
    protected List<ActivityFailure> failures;

    @OneToMany(mappedBy = "rootActivity")
    protected List<ActivityPull> pulls;

    @Column(name = "INSTALL_TYPE")
    protected Integer installType;

    public InstallType getInstallType() {
        return installType == null ? null : InstallType.fromId(installType);
    }

    public void setInstallType(InstallType installType) {
        this.installType = installType == null ? null : installType.getId();
    }


    public void setIsRunning(Boolean isRunning) {
        this.isRunning = isRunning;
    }

    public Boolean getIsRunning() {
        return isRunning;
    }


    public Integer getCurrentRunlife() {
        return currentRunlife;
    }

    public void setCurrentRunlife(Integer currentRunlife) {
        this.currentRunlife = currentRunlife;
    }


    public void setGeologyFluid(WellGeologyFluid geologyFluid) {
        this.geologyFluid = geologyFluid;
    }

    public WellGeologyFluid getGeologyFluid() {
        return geologyFluid;
    }

    public void setCommissionings(List<ActivityCommissioning> commissionings) {
        this.commissionings = commissionings;
    }

    public List<ActivityCommissioning> getCommissionings() {
        return commissionings;
    }

    public void setFailures(List<ActivityFailure> failures) {
        this.failures = failures;
    }

    public List<ActivityFailure> getFailures() {
        return failures;
    }

    public void setPulls(List<ActivityPull> pulls) {
        this.pulls = pulls;
    }

    public List<ActivityPull> getPulls() {
        return pulls;
    }


    public void setNpt(BigDecimal npt) {
        this.npt = npt;
    }

    public BigDecimal getNpt() {
        return npt;
    }

    public BigDecimal getSettingDepth() {
        return settingDepth;
    }

    public void setSettingDepth(BigDecimal settingDepth) {
        this.settingDepth = settingDepth;
    }


    public Employee getAppEngineer() {
        return appEngineer;
    }

    public void setAppEngineer(Employee appEngineer) {
        this.appEngineer = appEngineer;
    }


    public Employee getSpoolerTechnician() {
        return spoolerTechnician;
    }

    public void setSpoolerTechnician(Employee spoolerTechnician) {
        this.spoolerTechnician = spoolerTechnician;
    }


    public Employee getFsTechnician() {
        return fsTechnician;
    }

    public void setFsTechnician(Employee fsTechnician) {
        this.fsTechnician = fsTechnician;
    }

    public void setSystemType(ActivityInstallSystemType systemType) {
        this.systemType = systemType == null ? null : systemType.getId();
    }

    public ActivityInstallSystemType getSystemType() {
        return systemType == null ? null : ActivityInstallSystemType.fromId(systemType);
    }

    public void setCompletion(ActivityInstallCompletionType completion) {
        this.completion = completion == null ? null : completion.getId();
    }

    public ActivityInstallCompletionType getCompletion() {
        return completion == null ? null : ActivityInstallCompletionType.fromId(completion);
    }

    public void setTargetRunLife(Integer targetRunLife) {
        this.targetRunLife = targetRunLife;
    }

    public Integer getTargetRunLife() {
        return targetRunLife;
    }


    public void setDeviationSettingDepth(String deviationSettingDepth) {
        this.deviationSettingDepth = deviationSettingDepth;
    }

    public String getDeviationSettingDepth() {
        return deviationSettingDepth;
    }

    @Override
    protected void initItem(UserSessionSource userSessionSource, DataManager dataManager, UserRepository userRepository) {
        super.initItem(userSessionSource, dataManager, userRepository);
        setGeologyFluid(dataManager.create(WellGeologyFluid.class));

        geologyFluid.setEnergySource(WellEnergySource.GRID);
        geologyFluid.setFieldType(WellFieldType.LAND);
        super.setSystem(dataManager.create(System.class));
    }

    @Override
    protected ActivityType getActivityType() {
        return ActivityType.INSTALL;
    }
}