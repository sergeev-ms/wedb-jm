package com.borets.wedb.entity.activities;

import com.borets.wedb.constraints.CheckActivityDate;
import com.borets.wedb.entity.*;
import com.borets.wedb.entity.activities.representative.ClientRepresentative;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.entity.enums.ContractType;
import com.borets.wedb.entity.system.System;
import com.haulmont.cuba.core.entity.FileDescriptor;
import com.haulmont.cuba.core.entity.StandardEntity;
import com.haulmont.cuba.core.entity.annotation.PublishEntityChangedEvents;
import com.haulmont.cuba.core.global.AppBeans;
import com.haulmont.cuba.core.global.UserSessionSource;
import com.haulmont.cuba.security.global.UserSession;
import io.jmix.core.*;
import io.jmix.core.entity.annotation.OnDelete;
import io.jmix.core.metamodel.annotation.Composition;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.datatype.DatatypeFormatter;
import io.jmix.core.security.UserRepository;
import io.jmix.core.validation.group.UiCrossFieldChecks;
import org.springframework.security.core.userdetails.UserDetails;

import javax.annotation.PostConstruct;
import javax.persistence.Entity;
import javax.persistence.*;
import java.util.Date;
import java.util.List;

@JmixEntity
@CheckActivityDate(groups = UiCrossFieldChecks.class)
@PublishEntityChangedEvents
@DiscriminatorColumn(discriminatorType = DiscriminatorType.STRING)
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "WEDB_ACTIVITY", indexes = {
        @Index(name = "IDX_WEDB_ACTIVITY_AUTHOR", columnList = "AUTHOR_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_COUNTRY", columnList = "COUNTRY_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_CUSTOMER", columnList = "CUSTOMER_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_CONTRACT", columnList = "CONTRACT_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_SERVICE_FACILITY", columnList = "SERVICE_FACILITY_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_WELL", columnList = "WELL_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_ROOT_ACTIVITY", columnList = "ROOT_ACTIVITY_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_SYSTEM", columnList = "SYSTEM_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_PREV_ACTIVITY", columnList = "PREV_ACTIVITY_ID")
}, uniqueConstraints = {
        @UniqueConstraint(name = "IDX_WEDB_ACTIVITY_UNQ", columnNames = {"NUMBER_ACT, DELETE_TS"})
})
@Entity(name = "wedb$Activity")
public abstract class Activity extends StandardEntity {
    private static final long serialVersionUID = 6528845364507708044L;

    @Column(name = "NUMBER_ACT", unique = true)
    protected String numberAct;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_ACT", nullable = false)
    protected Date dateAct;

    @Column(name = "TYPE_ACT", length = 50)
    protected String typeAct;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PREV_ACTIVITY_ID")
    protected Activity prevActivity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_ID")
    protected Well well;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    protected CountryExt country;

    @Column(name = "STATE")
    protected Integer state;

    @Lob
    @Column(name = "COMMENTS")
    protected String comments;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID")
    protected Customer customer;

    @Column(name = "CONTRACT_TYPE")
    protected Integer contractType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CONTRACT_ID")
    protected Contract contract;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SERVICE_FACILITY_ID")
    protected ServiceFacility serviceFacility;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AUTHOR_ID")
    protected User author;

    @JoinTable(name = "WEDB_ACTIVITY_FILE_DESCRIPTOR_LINK",
            joinColumns = @JoinColumn(name = "ACTIVITY_ID"),
            inverseJoinColumns = @JoinColumn(name = "FILE_DESCRIPTOR_ID"))
    @ManyToMany
    protected List<FileDescriptor> files;

    @OneToMany(mappedBy = "activity")
    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    protected List<ActivityLog> activityLog;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ROOT_ACTIVITY_ID")
    protected ActivityInstall rootActivity;

    @OneToMany(mappedBy = "prevActivity")
    protected List<Activity> activities;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SYSTEM_ID")
    protected System system;

    @Column(name = "EXTERNAL_ID")
    protected String externalId;

    @JoinTable(name = "WEDB_ACTIVITY_EMPLOYEE_LINK",
            joinColumns = @JoinColumn(name = "ACTIVITY_ID", referencedColumnName = "ID"),
            inverseJoinColumns = @JoinColumn(name = "EMPLOYEE_ID", referencedColumnName = "ID"))
    @ManyToMany
    private List<Employee> crew;

    @OneToMany(mappedBy = "activity")
    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    private List<ClientRepresentative> clientRepresentatives;

    public void setClientRepresentatives(List<ClientRepresentative> clientRepresentatives) {
        this.clientRepresentatives = clientRepresentatives;
    }

    public List<ClientRepresentative> getClientRepresentatives() {
        return clientRepresentatives;
    }

    public void setActivityLog(List<ActivityLog> activityLog) {
        this.activityLog = activityLog;
    }

    public List<ActivityLog> getActivityLog() {
        return activityLog;
    }

    public List<Employee> getCrew() {
        return crew;
    }

    public void setCrew(List<Employee> crew) {
        this.crew = crew;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public void setSystem(System system) {
        this.system = system;
    }

    public System getSystem() {
        return system;
    }

    public void setActivities(List<Activity> activities) {
        this.activities = activities;
    }

    public List<Activity> getActivities() {
        return activities;
    }


    public ActivityInstall getRootActivity() {
        return rootActivity;
    }

    public void setRootActivity(ActivityInstall rootActivity) {
        this.rootActivity = rootActivity;
    }


    public ContractType getContractType() {
        return contractType == null ? null : ContractType.fromId(contractType);
    }

    public void setContractType(ContractType contractType) {
        this.contractType = contractType == null ? null : contractType.getId();
    }

    public Contract getContract() {
        return contract;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public void setTypeAct(ActivityType typeAct) {
        this.typeAct = typeAct == null ? null : typeAct.getId();
    }

    public ActivityType getTypeAct() {
        return typeAct == null ? null : ActivityType.fromId(typeAct);
    }


    public void setAuthor(User author) {
        this.author = author;
    }

    public User getAuthor() {
        return author;
    }


    public void setDateAct(Date dateAct) {
        this.dateAct = dateAct;
    }

    public Date getDateAct() {
        return dateAct;
    }


    public void setNumberAct(String numberAct) {
        this.numberAct = numberAct;
    }

    public String getNumberAct() {
        return numberAct;
    }

    public void setPrevActivity(Activity prevActivity) {
        this.prevActivity = prevActivity;
    }

    public Activity getPrevActivity() {
        return prevActivity;
    }

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public CountryExt getCountry() {
        return country;
    }


    public void setServiceFacility(ServiceFacility serviceFacility) {
        this.serviceFacility = serviceFacility;
    }

    public ServiceFacility getServiceFacility() {
        return serviceFacility;
    }


    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ActivityStatus getState() {
        return state == null ? null : ActivityStatus.fromId(state);
    }

    public void setState(ActivityStatus state) {
        this.state = state == null ? null : state.getId();
    }

    public void setFiles(List<FileDescriptor> files) {
        this.files = files;
    }

    public List<FileDescriptor> getFiles() {
        return files;
    }


    public void setWell(Well well) {
        this.well = well;
    }

    public Well getWell() {
        return well;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getComments() {
        return comments;
    }

    @DependsOnProperties({"numberAct", "dateAct"})
    @InstanceName
    public String getNamePattern() {
        final MessageTools messageTools = AppBeans.get(MessageTools.class);
        final Metadata metadata = AppBeans.get(Metadata.class);
        final DatatypeFormatter formatter = AppBeans.get(DatatypeFormatter.class);
        final EntityStates entityStates = AppBeans.get(EntityStates.class);
        final boolean isNew = entityStates.isNew(this);
        String namePattern;
        String instanceName;
        if (isNew) {
            final String message = messageTools.getEntityCaption(metadata.getClass(this.getClass()));
            namePattern = "New %s";
            instanceName = String.format(namePattern, message);
        } else {
            namePattern = "%s on %s";
            instanceName = String.format(namePattern, getNumberAct(), formatter.formatDate(this.getDateAct()));
        }
        return instanceName;
    }

    @PostConstruct
    protected void initItem(UserSessionSource userSessionSource, DataManager dataManager, UserRepository userRepository) {
        final UserSession userSession = userSessionSource.getUserSession();
        final UserDetails user = userRepository.loadUserByUsername(userSession.getUser().getUsername());
        setAuthor(((User) user));
        dataManager.load(CountryExt.class)
                .all()
                .optional()
                .ifPresent(this::setCountry);
        setState(ActivityStatus.EDITING);
        setTypeAct(getActivityType());
    }

    protected abstract ActivityType getActivityType();
}