package com.borets.wedb.listeners.activity;

import com.borets.wedb.core.ActivityListenerHelper;
import com.borets.wedb.entity.Well;
import com.borets.wedb.entity.WellCasingDetail;
import com.borets.wedb.entity.WellGeologyFluid;
import com.borets.wedb.entity.WellTubingDetail;
import com.borets.wedb.entity.activities.ActivityInstall;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.enums.SystemStatus;
import com.borets.wedb.entity.enums.UnitStatus;
import com.borets.wedb.entity.enums.WellStatus;
import com.borets.wedb.entity.system.System;
import com.haulmont.cuba.core.TransactionalDataManager;
import com.haulmont.cuba.core.app.events.EntityChangedEvent;
import com.haulmont.cuba.core.entity.contracts.Id;
import com.haulmont.cuba.core.global.View;
import io.jmix.core.FetchPlan;
import io.jmix.core.entity.EntityValues;
import org.slf4j.Logger;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import javax.inject.Inject;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component("wedb_ActivityInstallChangedListener")
public class ActivityInstallChangedListener {

    @Inject
    private TransactionalDataManager transactionalDataManager;
    @Inject
    private Logger log;
    @Inject
    private ActivityListenerHelper activityListenerHelper;

    @Order(Ordered.LOWEST_PRECEDENCE - 100)
    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void beforeCommit(EntityChangedEvent<ActivityInstall, UUID> event) {
        log.info("ActivityInstall:beforeCommit {} _started_ for {}", event.getType().name(), event.getEntityId());

        switch (event.getType()) {
            case CREATED:
            case UPDATED: {
                ActivityInstall activity = transactionalDataManager.load(event.getEntityId())
                        .view(viewBuilder -> viewBuilder
                                .addAll("dateAct", "numberAct", "state", "country", "customer", "serviceFacility")
                                .add("system", vb ->
                                        vb.addAll("title", "dateInstall", "install", "status", "country", "well")
                                                .add("systemUnits", systemUnitsVb -> systemUnitsVb
                                                        .add("unit", unitVb -> unitVb
                                                                .add("status")
                                                        )
                                                )
                                )
                                .add("geologyFluid", vb ->
                                        vb.addFetchPlan(FetchPlan.LOCAL)
                                                .add("casingDetails", FetchPlan.LOCAL)
                                                .add("tubingDetails", FetchPlan.LOCAL))
                                .add("well", vb ->
                                        vb.addAll("installDate", "customer", "serviceFacility")
                                                .add("geologyFluid", vbGf ->
                                                        vbGf.addFetchPlan(FetchPlan.LOCAL)
                                                                .add("casingDetails", FetchPlan.LOCAL)
                                                                .add("tubingDetails", FetchPlan.LOCAL))
                                ))
                        .one();
                final System system = activity.getSystem();
                if (event.getChanges().isChanged("country")) {
                    system.setCountry(activity.getCountry());
                    log.info("System {} country was setup to {}", system, activity.getCountry());
                }

                if (event.getChanges().isChanged("dateAct")) {
                    system.setDateInstall(activity.getDateAct());
                    log.info("System {} InstallDate was setup to {}", system, activity.getDateAct());
                }

                if (event.getChanges().isChanged("well")) {
                    system.setWell(activity.getWell());
                    log.info("System {} Well was setup to {}", system, activity.getWell());
                }

                if (EntityChangedEvent.Type.CREATED.equals(event.getType())) {
                    system.setInstall(activity);
                    log.info("System {} Install was setup to {}", system, activity);

                    system.setTitle(activity.getNumberAct() + "-SYS");
                    log.info("Title was setup to {}", system.getTitle());
                }

                if (event.getChanges().isChanged("state") && ActivityStatus.APPROVED.equals(activity.getState())) {
                    system.setStatus(SystemStatus.INSTALLED);
                    log.info("{} Status was setup to {}", system, system.getStatus());

                    setupFirstInstallDate(activity);
                    setupWellAttributesFromInstall(activity);
                    final Well well = transactionalDataManager.save(activity.getWell());
                    activityListenerHelper.changeWellStatus(well, WellStatus.INSTALLED);

                    activityListenerHelper.changeUnitsStatus(activity.getSystem(), UnitStatus.INSTALLED);
                    activityListenerHelper.processLogs(activity);
                }

                if (EntityChangedEvent.Type.CREATED.equals(event.getType())) {
                    activityListenerHelper.processTracking(activity);
                }

                transactionalDataManager.save(system);
            }
            break;
            case DELETED: {
                final Id<System, UUID> systemId = event.getChanges().getOldValue("system");
                if (systemId != null) {
                    transactionalDataManager.remove(transactionalDataManager.getReference(systemId));
                }
            }
            break;
        }
        log.info("ActivityInstall:beforeCommit {} _finished_ for {}", event.getType().name(), event.getEntityId());
    }

    private void setupFirstInstallDate(ActivityInstall activity) {
        Well well = activity.getWell();
        if (well.getInstallDate() == null || activity.getDateAct().before(well.getInstallDate())) {
            log.info("Changing {} installDate to {}", well, activity.getDateAct());
            well.setInstallDate(activity.getDateAct());
        }
    }

    private void setupWellAttributesFromInstall(ActivityInstall install) {
        Well well = install.getWell();
        List<String> attrNamesToCopy = Arrays.asList("customer", "serviceFacility");
        attrNamesToCopy.forEach(attrName ->
                EntityValues.setValue(well, attrName, EntityValues.getValue(install, attrName), true)
        );

        WellGeologyFluid.getPropertiesList()
                .forEach(property ->
                        EntityValues.setValue(well.getGeologyFluid(), property, EntityValues.getValue(install.getGeologyFluid(), property), true));

        syncCasingDetails(install, well);
        syncTubingDetails(install, well);

//        log.info("{} changed installDate to {}", well, install.getDateAct());
    }

    private void syncCasingDetails(ActivityInstall install, Well well) {
        final List<WellCasingDetail> casingDetailsToRemove = well.getGeologyFluid().getCasingDetails()
                .stream()
                .filter(wellCasingDetail ->
                        install.getGeologyFluid().getCasingDetails()
                                .stream()
                                .noneMatch(installCasingDetail ->
                                        installCasingDetail.equalsApplicable(wellCasingDetail)))
                .collect(Collectors.toList());
        casingDetailsToRemove.forEach(wellCasingDetail -> transactionalDataManager.remove(wellCasingDetail));


        final List<WellCasingDetail> casingDetailsToCreate = install.getGeologyFluid().getCasingDetails()
                .stream()
                .filter(installCasingDetail ->
                        well.getGeologyFluid().getCasingDetails()
                                .stream()
                                .noneMatch(wellCasingDetail ->
                                        wellCasingDetail.equalsApplicable(installCasingDetail)))
                .collect(Collectors.toList());

        casingDetailsToCreate.forEach(createFrom -> {
            final WellCasingDetail createTo = transactionalDataManager.create(WellCasingDetail.class);
            createTo.setWellGeologyFluid(well.getGeologyFluid());
            createTo.setOrder(createFrom.getOrder());
            createTo.setCasingSize(createFrom.getCasingSize());
            createTo.setCasingWeight(createFrom.getCasingWeight());
            createTo.setCasingLength(createFrom.getCasingLength());
            transactionalDataManager.save(createTo);
        });
    }

    private void syncTubingDetails(ActivityInstall install, Well well) {
        final List<WellTubingDetail> tubingDetailsToRemove = well.getGeologyFluid().getTubingDetails()
                .stream()
                .filter(wellTubingDetail ->
                        install.getGeologyFluid().getTubingDetails()
                                .stream()
                                .noneMatch(installTubingDetail ->
                                        installTubingDetail.equalsApplicable(wellTubingDetail)))
                .collect(Collectors.toList());
        tubingDetailsToRemove.forEach(tubingDetail -> transactionalDataManager.remove(tubingDetail));


        final List<WellTubingDetail> tubingDetailsToCreate = install.getGeologyFluid().getTubingDetails()
                .stream()
                .filter(installTubingDetail ->
                        well.getGeologyFluid().getTubingDetails()
                                .stream()
                                .noneMatch(wellTubingDetail ->
                                        wellTubingDetail.equalsApplicable(installTubingDetail)))
                .collect(Collectors.toList());

        tubingDetailsToCreate.forEach(createFrom -> {
            final WellTubingDetail createTo = transactionalDataManager.create(WellTubingDetail.class);
            createTo.setWellGeologyFluid(well.getGeologyFluid());
            createTo.setOrder(createFrom.getOrder());
            createTo.setTubeSize(createFrom.getTubeSize());
            createTo.setTubeLength(createFrom.getTubeLength());
            transactionalDataManager.save(createTo);
        });
    }
}