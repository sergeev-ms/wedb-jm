package com.borets.wedb.entity;

import com.borets.wedb.entity.User;
import com.borets.wedb.entity.enums.WellRequestStatus;
import com.haulmont.cuba.core.entity.annotation.PublishEntityChangedEvents;
import com.haulmont.cuba.core.global.AppBeans;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.security.global.UserSession;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.annotation.PostConstruct;
import javax.persistence.*;
import java.util.Optional;

@JmixEntity
@PublishEntityChangedEvents
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.STRING)
@Table(name = "WEDB_WELL_REQUEST")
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
        this.setAuthor(userSession.getUser());

        setRequestStatus(WellRequestStatus.EDITING);

        final DataManager dataManager = AppBeans.get(DataManager.class);
        final Optional<CountryExt> countryOptional = dataManager.secure()
                .load(CountryExt.class)
                .optional();
        countryOptional.ifPresent(this::setCountry);
    }
}