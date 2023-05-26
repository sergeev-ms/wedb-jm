package com.borets.wedb.entity.activities

import com.borets.wedb.AppBeans
import com.borets.wedb.constraints.CheckActivityDate
import com.borets.wedb.entity.*
import com.borets.wedb.entity.activities.representative.ClientRepresentative
import com.borets.wedb.entity.enums.ActivityStatus
import com.borets.wedb.entity.enums.ActivityType
import com.borets.wedb.entity.enums.ContractType
import com.borets.wedb.entity.system.System
import com.haulmont.cuba.core.entity.FileDescriptor
import com.haulmont.cuba.core.entity.annotation.PublishEntityChangedEvents
import com.haulmont.cuba.core.global.UserSessionSource
import io.jmix.core.*
import io.jmix.core.annotation.DeletedBy
import io.jmix.core.annotation.DeletedDate
import io.jmix.core.entity.annotation.JmixGeneratedValue
import io.jmix.core.entity.annotation.OnDelete
import io.jmix.core.metamodel.annotation.Composition
import io.jmix.core.metamodel.annotation.DependsOnProperties
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.datatype.DatatypeFormatter
import io.jmix.core.security.UserRepository
import io.jmix.core.validation.group.UiCrossFieldChecks
import io.jmix.data.impl.lazyloading.NotInstantiatedList
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import java.util.*
import javax.annotation.PostConstruct
import javax.persistence.*
import javax.persistence.Entity
import javax.persistence.Id

@JmixEntity
@CheckActivityDate(groups = [UiCrossFieldChecks::class])
@PublishEntityChangedEvents
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "WEDB_ACTIVITY", indexes = [
    Index(name = "IDX_WEDB_ACTIVITY_AUTHOR", columnList = "AUTHOR_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_COUNTRY", columnList = "COUNTRY_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_CUSTOMER", columnList = "CUSTOMER_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_CONTRACT", columnList = "CONTRACT_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_SERVICE_FACILITY", columnList = "SERVICE_FACILITY_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_WELL", columnList = "WELL_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_ROOT_ACTIVITY", columnList = "ROOT_ACTIVITY_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_SYSTEM", columnList = "SYSTEM_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_PREV_ACTIVITY", columnList = "PREV_ACTIVITY_ID")
], uniqueConstraints = [
    UniqueConstraint(name = "IDX_WEDB_ACTIVITY_UNQ", columnNames = ["NUMBER_ACT, DELETE_TS"])
])
@Entity(name = "wedb\$Activity")
abstract class Activity {
    @Column(name = "NUMBER_ACT", unique = true)
    var numberAct: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_ACT", nullable = false)
    var dateAct: Date? = null

    @Column(name = "TYPE_ACT", length = 50)
    protected var typeAct: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PREV_ACTIVITY_ID")
    var prevActivity: Activity? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_ID")
    var well: Well? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @Column(name = "STATE")
    private var state: Int? = null

    @Lob
    @Column(name = "COMMENTS")
    var comments: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID")
    var customer: Customer? = null

    @Column(name = "CONTRACT_TYPE")
    protected var contractType: Int? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CONTRACT_ID")
    var contract: Contract? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SERVICE_FACILITY_ID")
    var serviceFacility: ServiceFacility? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AUTHOR_ID")
    var author: User? = null

    @JoinTable(name = "WEDB_ACTIVITY_FILE_DESCRIPTOR_LINK",
            joinColumns = [JoinColumn(name = "ACTIVITY_ID", referencedColumnName = "ID")],
            inverseJoinColumns = [JoinColumn(name = "FILE_DESCRIPTOR_ID", referencedColumnName = "ID")])
    @ManyToMany
    var files: MutableList<FileDescriptor> = NotInstantiatedList()

    @OneToMany(mappedBy = "activity")
    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    var activityLog: MutableList<ActivityLog> = NotInstantiatedList()

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ROOT_ACTIVITY_ID")
    var rootActivity: ActivityInstall? = null

    @OneToMany(mappedBy = "prevActivity")
    var activities: MutableList<Activity> = NotInstantiatedList()

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SYSTEM_ID")
    var system: System? = null


    @Column(name = "EXTERNAL_ID")
    var externalId: String? = null

    @JoinTable(name = "WEDB_ACTIVITY_EMPLOYEE_LINK",
            joinColumns = [JoinColumn(name = "ACTIVITY_ID", referencedColumnName = "ID")],
            inverseJoinColumns = [JoinColumn(name = "EMPLOYEE_ID", referencedColumnName = "ID")])
    @ManyToMany
    var crew: MutableList<Employee> = NotInstantiatedList()

    @OneToMany(mappedBy = "activity")
    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    var clientRepresentatives: MutableList<ClientRepresentative> = NotInstantiatedList()


    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    var id: UUID? = null

    @Column(name = "VERSION", nullable = false)
    @Version
    var version: Int? = null

    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    var createdBy: String? = null

    @CreatedDate
    @Column(name = "CREATE_TS")
    @Temporal(TemporalType.TIMESTAMP)
    var createdDate: Date? = null

    @LastModifiedBy
    @Column(name = "UPDATED_BY", length = 50)
    var lastModifiedBy: String? = null

    @LastModifiedDate
    @Column(name = "UPDATE_TS")
    @Temporal(TemporalType.TIMESTAMP)
    var lastModifiedDate: Date? = null

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    var deletedBy: String? = null

    fun getContractType(): ContractType? = contractType?.let { ContractType.fromId(contractType!!) }

    fun setContractType(contractType: ContractType?) {
        this.contractType = contractType?.id
    }

    fun setTypeAct(typeAct: ActivityType?) {
        this.typeAct = typeAct?.id
    }

    fun getTypeAct(): ActivityType? = typeAct?.let { ActivityType.fromId(typeAct!!) }


    @DeletedDate
    @Column(name = "DELETE_TS")
    @Temporal(TemporalType.TIMESTAMP)
    var deletedDate: Date? = null

    @get:InstanceName
    @get:DependsOnProperties("numberAct", "dateAct")
    val namePattern: String
        get() {
            val messageTools = AppBeans.getBean(MessageTools::class.java)
            val metadata = AppBeans.getBean(Metadata::class.java)
            val formatter = AppBeans.getBean(DatatypeFormatter::class.java)
            val entityStates = AppBeans.getBean(EntityStates::class.java)
            val isNew = entityStates.isNew(this)
            val namePattern: String
            val instanceName: String
            if (isNew) {
                val message = messageTools.getEntityCaption(metadata.getClass(this.javaClass))
                namePattern = "New %s"
                instanceName = String.format(namePattern, message)
            } else {
                namePattern = "%s on %s"
                instanceName = String.format(namePattern, numberAct, formatter.formatDate(dateAct))
            }
            return instanceName
        }

    @PostConstruct
    protected open fun initItem(userSessionSource: UserSessionSource, dataManager: DataManager, userRepository: UserRepository) {
        val userSession = userSessionSource.userSession
        val user = userRepository.loadUserByUsername(userSession.user.username)
        author = user as User
        dataManager.load(CountryExt::class.java)
                .all()
                .optional()
                .ifPresent { country: CountryExt? -> this.country = country }
        setState(ActivityStatus.EDITING)
        setTypeAct(getActivityType())
    }

    protected abstract fun getActivityType() : ActivityType

    fun setState(state: ActivityStatus?) {
        this.state = state?.id
    }

    fun getState(): ActivityStatus? = state?.let { ActivityStatus.fromId(it) }

    companion object {
        private const val serialVersionUID = 6528845364507708044L
    }
}