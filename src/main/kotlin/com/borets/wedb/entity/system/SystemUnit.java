package com.borets.wedb.entity.system;

import com.borets.wedb.entity.enums.UnitCondition;
import com.borets.wedb.entity.enums.UnitOwner;
import com.borets.wedb.entity.enums.UnitTestingResult;
import com.borets.wedb.entity.enums.UnitVisualCheck;
import com.borets.wedb.entity.units.Unit;
import com.haulmont.cuba.core.entity.StandardEntity;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.annotation.PostConstruct;
import javax.persistence.*;

@JmixEntity
@Table(name = "WEDB_SYSTEM_UNIT", indexes = {
        @Index(name = "IDX_WEDB_SYSTEM_UNIT_UNIT", columnList = "UNIT_ID"),
        @Index(name = "IDX_WEDB_SYSTEM_UNIT_SYSTEM", columnList = "SYSTEM_ID")
})
@Entity(name = "wedb_SystemUnit")
public class SystemUnit extends StandardEntity {
    private static final long serialVersionUID = -465043829466205138L;

    @Column(name = "ORDER_")
    private Integer order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_ID")
    protected Unit unit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SYSTEM_ID")
    protected System system;

    @Column(name = "CONDITION_", length = 50)
    protected String condition;

    @Column(name = "OWNER")
    protected Integer owner;

    @Column(name = "IS_TESTED")
    protected Boolean isTested;

    @Column(name = "TESTING_RESULT")
    protected Integer testingResult;

    @Column(name = "VISUAL_CHECK")
    protected Integer visualCheck;

    @Column(name = "DISMANTLED")
    protected Boolean dismantled;

    @Column(name = "FAILED")
    protected Boolean failed;

    @Column(name = "FIRST_FAILED")
    protected Boolean firstFailed;

    @Column(name = "TRIAL")
    private Boolean trial = false;

    public Integer getOrder() {
        return order;
    }

    public void setOrder(Integer order) {
        this.order = order;
    }

    public Boolean getTrial() {
        return trial;
    }

    public void setTrial(Boolean trial) {
        this.trial = trial;
    }

    public Boolean getFirstFailed() {
        return firstFailed;
    }

    public void setFirstFailed(Boolean firstFailed) {
        this.firstFailed = firstFailed;
    }

    public Boolean getFailed() {
        return failed;
    }

    public void setFailed(Boolean failed) {
        this.failed = failed;
    }

    public Boolean getDismantled() {
        return dismantled;
    }

    public void setDismantled(Boolean dismantled) {
        this.dismantled = dismantled;
    }

    public Boolean getIsTested() {
        return isTested;
    }

    public void setIsTested(Boolean isTested) {
        this.isTested = isTested;
    }

    public UnitVisualCheck getVisualCheck() {
        return visualCheck == null ? null : UnitVisualCheck.fromId(visualCheck);
    }

    public void setVisualCheck(UnitVisualCheck visualCheck) {
        this.visualCheck = visualCheck == null ? null : visualCheck.getId();
    }

    public UnitTestingResult getTestingResult() {
        return testingResult == null ? null : UnitTestingResult.fromId(testingResult);
    }

    public void setTestingResult(UnitTestingResult testingResult) {
        this.testingResult = testingResult == null ? null : testingResult.getId();
    }

    public System getSystem() {
        return system;
    }

    public void setSystem(System system) {
        this.system = system;
    }

    public UnitOwner getOwner() {
        return owner == null ? null : UnitOwner.fromId(owner);
    }

    public void setOwner(UnitOwner owner) {
        this.owner = owner == null ? null : owner.getId();
    }

    public UnitCondition getCondition() {
        return condition == null ? null : UnitCondition.fromId(condition);
    }

    public void setCondition(UnitCondition condition) {
        this.condition = condition == null ? null : condition.getId();
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    @PostConstruct
    public void postConstruct() {
        setOwner(UnitOwner.BORETS);
        setCondition(UnitCondition.NEW);
        setIsTested(false);
        setDismantled(false);
        setFailed(false);
        setFirstFailed(false);
    }
}