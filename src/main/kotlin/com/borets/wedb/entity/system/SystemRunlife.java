package com.borets.wedb.entity.system;

import com.haulmont.cuba.core.entity.BaseUuidEntity;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.JmixProperty;

import java.util.Date;

@JmixEntity(name = "wedb_SystemRunlife")
public class SystemRunlife extends BaseUuidEntity {
    private static final long serialVersionUID = 1293319926195392206L;

    @DependsOnProperties(value = {""})
    @JmixProperty
    protected Date windowBegin;

    @DependsOnProperties(value = {""})
    @JmixProperty
    protected Date windowEnd;

    @DependsOnProperties(value = {""})
    @JmixProperty
    protected Boolean isStoppedByClientDecision;

    @DependsOnProperties(value = {""})
    @JmixProperty
    protected Boolean isRunsInsideWindow;

    @DependsOnProperties(value = {""})
    @JmixProperty
    protected Boolean isOutWithoutStop;

    @DependsOnProperties(value = {""})
    @JmixProperty
    protected Boolean isStoppedInsideWindow;

    @DependsOnProperties(value = {""})
    @JmixProperty
    protected Integer runlife;

    public Integer getRunlife() {
        return runlife;
    }

    public void setRunlife(Integer runlife) {
        this.runlife = runlife;
    }

    public Date getWindowEnd() {
        return windowEnd;
    }

    public void setWindowEnd(Date windowEnd) {
        this.windowEnd = windowEnd;
    }

    public Date getWindowBegin() {
        return windowBegin;
    }

    public void setWindowBegin(Date windowBegin) {
        this.windowBegin = windowBegin;
    }

    public Boolean getIsStoppedInsideWindow() {
        return isStoppedInsideWindow;
    }

    public void setIsStoppedInsideWindow(Boolean isStoppedInsideWindow) {
        this.isStoppedInsideWindow = isStoppedInsideWindow;
    }

    public Boolean getIsOutWithoutStop() {
        return isOutWithoutStop;
    }

    public void setIsOutWithoutStop(Boolean isOutWithoutStop) {
        this.isOutWithoutStop = isOutWithoutStop;
    }

    public Boolean getIsRunsInsideWindow() {
        return isRunsInsideWindow;
    }

    public void setIsRunsInsideWindow(Boolean isRunsInsideWindow) {
        this.isRunsInsideWindow = isRunsInsideWindow;
    }

    public Boolean getIsStoppedByClientDecision() {
        return isStoppedByClientDecision;
    }

    public void setIsStoppedByClientDecision(Boolean isStoppedByClientDecision) {
        this.isStoppedByClientDecision = isStoppedByClientDecision;
    }

}