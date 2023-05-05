package com.borets.wedb.entity;

import com.haulmont.cuba.core.entity.BaseIntegerIdEntity;
import com.haulmont.cuba.core.global.DesignSupport;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@DesignSupport("{'dbView':true,'imported':true}")
@AttributeOverrides({
        @AttributeOverride(name = "id", column = @Column(name = "Code"))
})
@Table(name = "OneCCodeWchPartMap")
@Entity(name = "wedb_OneCCodeWchPartMap")
public class OneCCodeWchPartMap extends BaseIntegerIdEntity {
    private static final long serialVersionUID = -5898344812594136268L;
    @Column(name = "WCHPartNumber", length = 8)
    protected String wCHPartNumber;

    public String getWCHPartNumber() {
        return wCHPartNumber;
    }

    public void setWCHPartNumber(String wCHPartNumber) {
        this.wCHPartNumber = wCHPartNumber;
    }
}