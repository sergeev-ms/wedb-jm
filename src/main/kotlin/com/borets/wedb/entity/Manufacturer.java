package com.borets.wedb.entity;

import com.haulmont.chile.core.annotations.NamePattern;
import com.haulmont.cuba.core.entity.BaseUuidEntity;
import com.haulmont.cuba.core.entity.SoftDelete;
import io.jmix.core.annotation.DeletedBy;
import io.jmix.core.annotation.DeletedDate;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.util.Date;

@JmixEntity
@Table(name = "WEDB_MANUFACTURER")
@Entity(name = "wedb$Manufacturer")
public class Manufacturer extends BaseUuidEntity implements SoftDelete {
    private static final long serialVersionUID = -6516696522502988393L;

    @DeletedDate
    @Column(name = "DELETE_TS")
    protected Date deleteTs;

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    protected String deletedBy;

    @InstanceName
    @Column(name = "NAME")
    protected String name;

    @Override
    public Boolean isDeleted() {
        return deleteTs != null;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }


}