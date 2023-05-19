package com.borets.wedb.entity;

import com.borets.wedb.entity.enums.WellRequestStatus;
import com.haulmont.cuba.core.entity.annotation.PublishEntityChangedEvents;
import com.haulmont.cuba.core.global.AppBeans;
import com.haulmont.cuba.security.global.UserSession;
import io.jmix.core.DataManager;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.annotation.PostConstruct;
import javax.persistence.*;
import java.util.Optional;

@JmixEntity
@PublishEntityChangedEvents
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(discriminatorType = DiscriminatorType.STRING)
@Table(name = "WEDB_WELL_REQUEST", indexes = {
        @Index(name = "IDX_WEDB_WELL_COUNTRY", columnList = "COUNTRY_ID"),
        @Index(name = "IDX_WEDB_WELL_CUSTOMER", columnList = "CUSTOMER_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_AREA", columnList = "AREA_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_BASIN", columnList = "BASIN_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_DISTRICT", columnList = "DISTRICT_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_OILFIELD", columnList = "OILFIELD_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_PAD", columnList = "PAD_ID"),
        @Index(name = "IDX_WEDB_WELL_ON_RESERVOIR", columnList = "RESERVOIR_ID"),
        @Index(name = "IDX_WEDB_WELL_SERVICE_FACILITY", columnList = "SERVICE_FACILITY_ID"),
        @Index(name = "IDX_WEDB_WELL_REQUEST_WELL_TO_EDIT", columnList = "WELL_TO_EDIT_ID"),
        @Index(name = "IDX_WEDB_WELL_REQUEST_AUTHOR", columnList = "AUTHOR_ID"),
})
@Entity(name = "wedb$WellRequest")
public class RequestWell extends WellSC {
    private static final long serialVersionUID = 2158502708462888647L;

    @Column(name = "REQUEST_STATUS")
    protected Integer requestStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AUTHOR_ID")
    protected User author;

    public void setAuthor(User author) {
        this.author = author;
    }

    public User getAuthor() {
        return author;
    }

    public WellRequestStatus getRequestStatus() {
        return requestStatus == null ? null : WellRequestStatus.fromId(requestStatus);
    }

    public void setRequestStatus(WellRequestStatus requestStatus) {
        this.requestStatus = requestStatus == null ? null : requestStatus.getId();
    }

    @PostConstruct
    protected void init() {
        final UserSession userSession = AppBeans.get(UserSession.class);
        this.setAuthor(((User) userSession.getUser()));

        setRequestStatus(WellRequestStatus.EDITING);

        final DataManager dataManager = AppBeans.get(io.jmix.core.DataManager.class);
        final Optional<CountryExt> countryOptional = dataManager
                .load(CountryExt.class)
                .all()
                .optional();
        countryOptional.ifPresent(this::setCountry);
    }
}