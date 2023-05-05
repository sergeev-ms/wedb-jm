package com.borets.wedb.entity.system;

import com.haulmont.chile.core.annotations.NamePattern;
import com.haulmont.cuba.core.entity.StandardEntity;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@JmixEntity
@Table(name = "WEDB_MOTOR_SIZE")
@Entity(name = "wedb_MotorSize")
public class MotorSize extends StandardEntity {
    private static final long serialVersionUID = -3064990114496019710L;

    @InstanceName
    @Column(name = "TITLE")
    protected String title;

    @Column(name = "CODE")
    protected String code;

    @Column(name = "VALUE_")
    protected Integer value;

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}