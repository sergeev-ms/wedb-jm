package com.borets.wedb.core;

import com.borets.addon.pn.entity.Part;
import com.borets.wedb.config.EmailTemplateConfig;
import com.borets.wedb.entity.*;
import com.borets.wedb.entity.User;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.activities.ActivityInstall;
import com.borets.wedb.entity.enums.UnitStatus;
import com.borets.wedb.entity.enums.WellStatus;
import com.borets.wedb.entity.system.System;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.entity.units.Unit;
import com.google.common.base.Strings;
import com.haulmont.addon.emailtemplates.core.EmailTemplatesAPI;
import com.haulmont.addon.emailtemplates.exceptions.ReportParameterTypeChangedException;
import com.haulmont.addon.emailtemplates.exceptions.TemplateNotFoundException;
import com.haulmont.cuba.core.TransactionalDataManager;
import com.haulmont.cuba.core.app.EmailerConfig;
import io.jmix.core.TimeSource;
import io.jmix.email.EmailInfo;
import io.jmix.email.Emailer;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;

import javax.inject.Inject;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component(ActivityListenerHelper.NAME)
public class ActivityListenerHelper {
    public static final String NAME = "wedb_ActivityListenerHelper";
    @Inject
    private Logger log;
    @Inject
    private TransactionalDataManager transactionalDataManager;
    @Inject
    private TimeSource timeSource;
    @Inject
    private EmailTemplatesAPI emailTemplatesAPI;
    @Inject
    private EmailTemplateConfig emailTemplateConfig;
    @Inject
    private EmailerConfig emailerConfig;
    @Inject
    private Emailer emailerAPI;
    @Inject
    private EntityWebLinks entityWebLinks;

    public void changeUnitsStatus(@NotNull System system, @NotNull UnitStatus unitStatus) {
        system.getSystemUnits().stream()
                .map(SystemUnit::getUnit)
                .forEach(unit -> {
                    unit.setStatus(unitStatus);
                    log.info("{} status was changed to {}", unit, unitStatus.name());
                    transactionalDataManager.save(unit);
                });
    }

    public void changeWellStatus(@NotNull Well well, @NotNull WellStatus wellStatus) {
        well.setStatus(wellStatus);
        transactionalDataManager.save(well);
        log.info("{} status was changed to {}", well, wellStatus.name());
    }

    public void processLogs(@NotNull Activity activity) {
        final List<SystemUnit> systemUnits = activity.getSystem().getSystemUnits();
        List<Unit> units = systemUnits.stream()
                .map(SystemUnit::getUnit)
                .collect(Collectors.toList());
        if (CollectionUtils.isEmpty(units)) {
            log.warn("Activity couldn't be processed because of empty Unit list");
            return;
        }
        log.info("Processing Activity logs");
        List<Unit> logUnits = new ArrayList<>();
        List<Unit> copyOfUnits = new ArrayList<>(units);
        List<ActivityLog> currLogs = activity.getActivityLog();

        if (!CollectionUtils.isEmpty(currLogs)) {
            currLogs.forEach(unitActionLog -> logUnits.add(unitActionLog.getUnit()));
        }

        List<Unit> copyOfLogUnits = new ArrayList<>(logUnits);

        logUnits.removeAll(copyOfUnits);
        if (logUnits.size() > 0) {
            activity.getActivityLog().stream()
                    .filter(activityLog -> logUnits.contains(activityLog.getUnit()))
                    .forEach(transactionalDataManager::remove);
        }

        copyOfUnits.removeAll(copyOfLogUnits);
        if (copyOfUnits.size() > 0) {
            copyOfUnits.forEach(unit -> {
                ActivityLog logItem = transactionalDataManager.create(ActivityLog.class);
                logItem.setWell(activity.getWell());
                logItem.setUnit(unit);
                logItem.setActivityDate(activity.getDateAct());
                logItem.setActivityType(activity.getTypeAct());
                logItem.setActivity(activity);

                //quickfix
                systemUnits.stream()
                        .filter(systemUnit -> systemUnit.getUnit().equals(unit))
                        .findFirst()
                        .ifPresent(systemUnit -> logItem.setUnitCondition(systemUnit.getCondition()));

                logItem.setInitialActivity(activity.getRootActivity());
                logItem.setSystem(activity.getSystem());
                transactionalDataManager.save(logItem);
            });
        }
        copyOfUnits = new ArrayList<>(units);
        copyOfUnits.retainAll(copyOfLogUnits);
        copyOfUnits.forEach(unit -> {
            //TODO Обновление элементов
        });
    }

    public void processTracking(@NotNull Activity activity) {
        activity.getSystem().getSystemUnits().stream()
                .map(SystemUnit::getUnit)
                .forEach(unit -> {
                    log.info("{} status is {}", unit, unit.getStatus().name());

                    final TrackingUnit trackingUnit = getTrackingUnit(unit);
                    final TrackingPart trackingPart = getTrackingPart(unit);

                    if (trackingUnit != null) {
                        log.info("Found TrackingUnit");
                        if (checkOccurrence(trackingUnit, timeSource.currentTimestamp())) {
                            log.info("Today date placed inside of date interval. Will send an email.");
                            sendEmail(trackingUnit, activity, unit);
                        } else log.info("No need to send an email, because of date");
                    }
                    if (trackingPart != null) {
                        log.info("Found TrackingPart");
                        if (checkOccurrence(trackingPart, timeSource.currentTimestamp())) {
                            log.info("Today date placed inside of date interval. Will send an email.");
                            sendEmail(trackingPart, activity, unit);
                        } else log.info("No needed to send an email, because of date");
                    }
                });
    }

    public void setRootActivity(Activity activity) {
        final ActivityInstall rootActivity = getRootActivity(activity);
        log.info("New RootActivity is: {}", rootActivity);
        activity.setValue("rootActivity", rootActivity, true);
    }

    private ActivityInstall getRootActivity(Activity activity) {
        final Activity prevActivity = activity.getPrevActivity();
        if (prevActivity == null)
            return ((ActivityInstall) activity);
        else {
            final Activity reloadedActivity = transactionalDataManager.load(Activity.class)
                    .id(prevActivity.getId())
                    .view("activity-to-get-first")
                    .one();
            return getRootActivity(reloadedActivity);
        }
    }

    private TrackingPart getTrackingPart(Unit unit) {
        final Part partNumber = unit.getPartNumber();
        if (partNumber == null)
            return null;
        return transactionalDataManager.load(TrackingPart.class)
                .query("select e from wedb_TrackingPart e where e.part = :part")
                .parameter("part", partNumber)
                .view("with-lookups")
                .optional()
                .orElse(null);
    }

    private TrackingUnit getTrackingUnit(Unit unit) {
        return transactionalDataManager.load(TrackingUnit.class)
                .query("select e from wedb_TrackingUnit e where e.unit = :unit")
                .parameter("unit", unit)
                .view("with-lookups")
                .optional()
                .orElse(null);
    }

    private boolean checkOccurrence(Tracking tracking, Date date) {
        return !(date.after(tracking.getDateEnd()) || date.before(tracking.getDateStart()));
    }

    private void sendEmail(Tracking tracking, Activity activity, Unit unit) {

        final ProcessRole role = tracking.getRole();
        final Stream<String> emailStream = role.getUsers().stream()
                .map(User::getEmail)
                .filter(s -> !Strings.isNullOrEmpty(s));

        final Integer crl;
        final Integer trl;
        if (activity instanceof ActivityInstall) {
            crl = ((ActivityInstall) activity).getCurrentRunlife();
            trl = ((ActivityInstall) activity).getTargetRunLife();
        } else {
            crl = activity.getRootActivity().getCurrentRunlife();
            trl = activity.getRootActivity().getTargetRunLife();
        }

        float ratio = 0;
        if (Optional.ofNullable(crl).orElse(0) != 0 && Optional.ofNullable(trl).orElse(0) != 0)
            ratio = crl.floatValue() / trl.floatValue();
        try {
            EmailInfo emailInfo = emailTemplatesAPI.buildFromTemplate(emailTemplateConfig.getTrackingEmailTemplateCode())
                    .setFrom(emailerConfig.getFromAddress())
                    .setBodyParameter("unit", unit)
                    .setBodyParameter("unitLink", entityWebLinks.getEditLink(unit))
                    .setBodyParameter("activity", activity)
                    .setBodyParameter("activityLink", entityWebLinks.getEditLink(activity))
                    .setBodyParameter("ratio", ratio)
                    .setBodyParameter("trackingLink", entityWebLinks.getEditLink(tracking))
                    .setBodyParameter("tracking", tracking)
                    .setBodyParameter("crl", crl)
                    .setBodyParameter("trl", trl)
                    .generateEmail();
            emailStream.forEach(email -> {
                emailInfo.setAddresses(email);
                emailerAPI.sendEmailAsync(emailInfo);
            });
        } catch (ReportParameterTypeChangedException | TemplateNotFoundException e) {
            log.error("Problem while generating email: {}", ExceptionUtils.getStackTrace(e));
        }
    }
}