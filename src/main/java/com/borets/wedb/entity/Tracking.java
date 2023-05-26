package com.borets.wedb.entity;

import com.haulmont.cuba.core.entity.*;
import com.haulmont.cuba.core.global.AppBeans;
import io.jmix.core.TimeSource;
import io.jmix.core.annotation.DeletedBy;
import io.jmix.core.annotation.DeletedDate;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.data.DdlGeneration;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import javax.annotation.PostConstruct;
import javax.persistence.*;
import java.util.Date;
import java.util.UUID;

@DdlGeneration(unmappedConstraints = {"FK_WEDB_TRACKING_ON_PART"})
@JmixEntity
@Table(name = "WEDB_TRACKING", indexes = {
        @Index(name = "IDX_WEDB_TRACKING_PART", columnList = "PART_ID"),
        @Index(name = "IDX_WEDB_TRACKING_ROLE", columnList = "ROLE_ID"),
        @Index(name = "IDX_WEDB_TRACKING_UNIT", columnList = "UNIT_ID")
})
@Entity(name = "wedb_Tracking")
public class Tracking extends BaseIntegerIdEntity implements SoftDelete, Updatable, Creatable, HasUuid {
    private static final long serialVersionUID = -2613248720674443793L;

    @Temporal(TemporalType.TIMESTAMP)
    @CreatedDate
    @Column(name = "CREATE_TS")
    protected Date createTs;

    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    protected String createdBy;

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

    @Column(name = "UUID")
    protected UUID uuid;

    @Column(name = "NAME")
    protected String name;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_START")
    protected Date dateStart;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_END")
    protected Date dateEnd;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ROLE_ID")
    protected ProcessRole role;

    @Column(name = "COMMENT_")
    protected String comment;

    @Column(name = "NOTIFY_ON_END")
    protected Boolean notifyOnEnd;

    @Column(name = "IS_NOTIFIED")
    protected Boolean isNotified;

    public Boolean getIsNotified() {
        return isNotified;
    }

    public void setIsNotified(Boolean isNotified) {
        this.isNotified = isNotified;
    }

    public Boolean getNotifyOnEnd() {
        return notifyOnEnd;
    }

    public void setNotifyOnEnd(Boolean notifyOnEnd) {
        this.notifyOnEnd = notifyOnEnd;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setRole(ProcessRole role) {
        this.role = role;
    }

    public ProcessRole getRole() {
        return role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public UUID getUuid() {
        return uuid;
    }

    @Override
    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    @Override
    public Boolean isDeleted() {
        return deleteTs != null;
    }

    public Date getDateEnd() {
        return dateEnd;
    }

    public void setDateEnd(Date dateEnd) {
        this.dateEnd = dateEnd;
    }

    public Date getDateStart() {
        return dateStart;
    }

    public void setDateStart(Date dateStart) {
        this.dateStart = dateStart;
    }

    @Override
    public String getDeletedBy() {
        return deletedBy;
    }

    @Override
    public void setDeletedBy(String deletedBy) {
        this.deletedBy = deletedBy;
    }

    @Override
    public Date getDeleteTs() {
        return deleteTs;
    }

    @Override
    public void setDeleteTs(Date deleteTs) {
        this.deleteTs = deleteTs;
    }

    @Override
    public String getUpdatedBy() {
        return updatedBy;
    }

    @Override
    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    @Override
    public Date getUpdateTs() {
        return updateTs;
    }

    @Override
    public void setUpdateTs(Date updateTs) {
        this.updateTs = updateTs;
    }

    @Override
    public String getCreatedBy() {
        return createdBy;
    }

    @Override
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public Date getCreateTs() {
        return createTs;
    }

    @Override
    public void setCreateTs(Date createTs) {
        this.createTs = createTs;
    }

    @PostConstruct
    void init() {
        final TimeSource timeSource = AppBeans.get(TimeSource.class);
        setDateStart(timeSource.currentTimestamp());
        setIsNotified(false);
        setNotifyOnEnd(true);
    }
}