package com.borets.wedb.web.activities.set;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Oilfield;
import com.borets.wedb.entity.Well;
import com.borets.wedb.entity.activities.*;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.system.System;
import com.borets.wedb.web.activities.install.ActivityInstallEdit;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.UserSessionSource;
import com.haulmont.cuba.gui.components.*;
import io.jmix.core.entity.KeyValueEntity;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.UiComponents;
import io.jmix.ui.action.BaseAction;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.Component;
import io.jmix.ui.component.DateField;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.component.LinkButton;
import io.jmix.ui.model.CollectionChangeType;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.model.KeyValueCollectionContainer;
import io.jmix.ui.model.KeyValueCollectionLoader;
import io.jmix.ui.screen.Install;
import io.jmix.ui.screen.MessageBundle;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.Screen;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.Target;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.apache.commons.lang3.StringUtils;

import javax.inject.Inject;
import java.sql.Date;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;

@UiController("wedb_ActivitySetBrowse")
@UiDescriptor("activity-set-browse.xml")
public class ActivitySetBrowse extends Screen {
    public static final String GREY_IMAGE_PATH = "images/circle-16-grey.png";
    public static final String RED_IMAGE_PATH = "images/circle-16-red.png";
    public static final String GREEN_IMAGE_PATH = "images/circle-16-green.png";
    public static final String YELLOW_IMAGE_PATH = "images/circle-16-yellow.png";
    public static final String INSTALL_PROPERTY = "activityInstall";
    public static final String COMMISSIONING_PROPERTY = "activityCommissioning";
    public static final String FAILURE_PROPERTY = "activityFailure";
    public static final String PULL_PROPERTY = "activityPull";
    public static final String WELL_PROPERTY = "well";
    public static final String SYSTEM_PROPERTY = "system";
    public static final String CUSTOMER_PROPERTY = "customer";
    public static final String COUNTRY_PROPERTY = "country";

    @Inject
    private DataManager dataManager;
    @Inject
    private UserSessionSource userSessionSource;
    @Inject
    private MessageBundle messageBundle;
    @Inject
    private UiComponents uiComponents;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private KeyValueCollectionLoader activitySetDl;
    @Inject
    private GroupTable<KeyValueEntity> activitySetsTable;
    @Inject
    private KeyValueCollectionContainer activitySetDc;
    @Inject
    private CollectionContainer<Well> wellDc;
    @Inject
    private CollectionContainer<Oilfield> oilfieldDc;
    @Inject
    private CollectionContainer<CountryExt> countryDc;
    @Inject
    private CollectionLoader<CountryExt> countryDl;
    @Inject
    private CollectionLoader<Oilfield> oilfieldDl;
    @Inject
    private CollectionLoader<Well> wellDl;

    @Inject
    private DateField<Date> instDateFrom;
    @Inject
    private DateField<Date> instDateTo;
    @Inject
    private DateField<Date> commDateFrom;
    @Inject
    private DateField<Date> commDateTo;
    @Inject
    private DateField<Date> failDateFrom;
    @Inject
    private DateField<Date> failDateTo;

    private DecimalFormat percentFormat;

    @Subscribe
    private void onInit(InitEvent event) {
        percentFormat = (DecimalFormat) NumberFormat.getPercentInstance(userSessionSource.getLocale());
        percentFormat.setMultiplier(100);
        percentFormat.setMaximumFractionDigits(2);
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        activitySetDl.load();
        countryDl.load();
        oilfieldDl.load();
        wellDl.load();
    }

    @Install(to = "activitySetsTable.ratio", subject = "formatter")
    private String activitySetsTableRatioFormatter(Object object) {
        return object == null ? "" : percentFormat.format(object);
    }

    @Subscribe(id = "activitySetDc", target = Target.DATA_CONTAINER)
    public void onActivitySetDcCollectionChange(CollectionContainer.CollectionChangeEvent<KeyValueEntity> event) {
        if (CollectionChangeType.REFRESH.equals(event.getChangeType())) {
            event.getSource().getItems().forEach(keyValueEntity -> {
                final System system = keyValueEntity.getValue("system");
                if (system != null)
                    keyValueEntity.setValue("currentRunlife", system.getCrl());

                Integer currentRunlife = keyValueEntity.getValue("currentRunlife");
                Integer targetRunlife = keyValueEntity.getValue("targetRunLife");
                if (currentRunlife != null && targetRunlife != null) {
                    keyValueEntity.setValue("ratio", currentRunlife.floatValue() / targetRunlife.floatValue());
                }
            });
        }
    }


    @Subscribe("searchBtn")
    private void onSearchBtnClick(Button.ClickEvent event) {
        if (countryDc.getItemOrNull() != null)
            activitySetDl.setParameter("country", countryDc.getItem());
        else activitySetDl.removeParameter("country");
        if (oilfieldDc.getItemOrNull() != null)
            activitySetDl.setParameter("oilfield", oilfieldDc.getItem());
        else activitySetDl.removeParameter("oilfield");
        if (wellDc.getItemOrNull() != null)
            activitySetDl.setParameter(WELL_PROPERTY, wellDc.getItem());
        else activitySetDl.removeParameter(WELL_PROPERTY);
        if (instDateFrom.getValue() != null)
            activitySetDl.setParameter("instDateFrom", instDateFrom.getValue());
        else activitySetDl.removeParameter("instDateFrom");
        if (instDateTo.getValue() != null)
            activitySetDl.setParameter("instDateTo", instDateTo.getValue());
        else activitySetDl.removeParameter("instDateTo");
        if (commDateFrom.getValue() != null)
            activitySetDl.setParameter("commDateFrom", commDateFrom.getValue());
        else activitySetDl.removeParameter("commDateFrom");
        if (commDateTo.getValue() != null)
            activitySetDl.setParameter("commDateTo", commDateTo.getValue());
        else activitySetDl.removeParameter("commDateTo");
        if (failDateFrom.getValue() != null)
            activitySetDl.setParameter("failDateFrom", failDateFrom.getValue());
        else activitySetDl.removeParameter("failDateFrom");
        if (failDateTo.getValue() != null)
            activitySetDl.setParameter("failDateTo", failDateTo.getValue());
        else activitySetDl.removeParameter("failDateTo");
        activitySetDl.load();
    }

    public Component generateInstallCell(KeyValueEntity entity) {
        ActivityInstall install = entity.getValue(INSTALL_PROPERTY);
        return install == null ? null : getExistingActivityLink(install, ActivityInstall.class);
    }


    public Component generateCommissioningCell(KeyValueEntity entity) {
        ActivityCommissioning commissioning = entity.getValue(COMMISSIONING_PROPERTY);
        final Activity install = entity.getValue(INSTALL_PROPERTY);
        final Activity failure = entity.getValue(FAILURE_PROPERTY);
        final Activity pull = entity.getValue(PULL_PROPERTY);


        if (commissioning != null)
            return getExistingActivityLink(commissioning, ActivityCommissioning.class);
        else if (install != null && failure == null && pull == null)
            return getCreateNewActivityLink(install, ActivityCommissioning.class, entity);
        else return null;
    }


    public Component generateFailureCell(KeyValueEntity entity) {
        ActivityFailure failure = entity.getValue(FAILURE_PROPERTY);
        final Activity commissioning = entity.getValue(COMMISSIONING_PROPERTY);
        final Activity pull = entity.getValue(PULL_PROPERTY);

        if (failure != null)
            return getExistingActivityLink(failure, ActivityFailure.class);
        else if (commissioning != null && pull == null)
            return getCreateNewActivityLink(commissioning, ActivityFailure.class, entity);
        else return null;
    }

    public Component generatePullCell(KeyValueEntity entity) {
        ActivityPull pull = entity.getValue(PULL_PROPERTY);
        final Activity activity = entity.getValue(FAILURE_PROPERTY);

        if (pull != null)
            return getExistingActivityLink(pull, ActivityPull.class);
        else if (activity != null)
            return getCreateNewActivityLink(activity, ActivityPull.class, entity);
        else return null;
    }

    private <T extends Activity> LinkButton getExistingActivityLink(T activity, Class<T> clazz) {
        final LinkButton linkButton = uiComponents.create(LinkButton.class);
        if (!ActivityStatus.APPROVED.equals(activity.getState()))
            linkButton.setStyleName("unapproved");
        linkButton.setAction(new BaseAction("edit").withHandler(actionPerformedEvent -> {
                    final T reload = dataManager.reload(activity, "activity-edit-view");
                    screenBuilders.editor(clazz, this)
                            .withOpenMode(OpenMode.NEW_TAB)
                            .editEntity(reload)
                            .build().show();
                }
        ));

        final SimpleDateFormat simpleDateFormatter = new SimpleDateFormat(messageBundle.getMessage("dateFormat"));
        final String date = simpleDateFormatter.format(activity.getDateAct());
        linkButton.setCaption(date);
        return linkButton;
    }

    private <T extends Activity> LinkButton getCreateNewActivityLink(Activity prevActivity,
                                                                     Class<T> clazz,
                                                                     KeyValueEntity kvEntity) {
        final LinkButton linkButton = uiComponents.create(LinkButton.class);
        linkButton.setAction(new BaseAction("create")
                .withHandler(actionPerformedEvent -> {
                    final System system = kvEntity.getValue(SYSTEM_PROPERTY);
                    if (system == null)
                        return;

                    final System systemReloaded = dataManager.reload(system, "system-with-units-view");

                    final Screen screen = screenBuilders.editor(clazz, this)
                            .newEntity()
                            .withOpenMode(OpenMode.NEW_TAB)
                            .withInitializer(activity -> {
                                activity.setCountry(kvEntity.getValue(COUNTRY_PROPERTY));
                                activity.setSystem(systemReloaded);
                                activity.setWell(kvEntity.getValue(WELL_PROPERTY));
                                activity.setCustomer(kvEntity.getValue(CUSTOMER_PROPERTY));
                                activity.setContract(kvEntity.getValue("contract"));
                                activity.setContractType(kvEntity.getValue("contractType"));
                                activity.setPrevActivity(prevActivity);
                            })
                            .build();
                    screen.addAfterCloseListener(afterCloseEvent -> {
                        if (afterCloseEvent.getCloseAction().equals(WINDOW_COMMIT_AND_CLOSE_ACTION))
                            kvEntity.setValue(StringUtils.uncapitalize(clazz.getSimpleName()), ((StandardEditor) screen).getEditedEntity());
                    });
                    screen.show();
                }));
        linkButton.setCaption(messageBundle.getMessage("linkButton.caption"));
        return linkButton;
    }

    @Subscribe("activitySetsTable.edit")
    private void onactivitySetsTableEdit(Action.ActionPerformedEvent event) {
        final Well well = activitySetDc.getItem().getValue("well");
        screenBuilders.editor(Well.class, this)
                .editEntity(well)
                .build().show();
    }

    @Install(to = "activitySetsTable", subject = "iconProvider")
    private Object activitySetsTableIconProvider(Object object) {
        final KeyValueEntity entity = (KeyValueEntity) object;
        Integer currentRunlife = entity.getValue("currentRunlife");
        Integer targetRunLife = entity.getValue("targetRunLife");
        ActivityPull pull = entity.getValue(PULL_PROPERTY);
        ActivityFailure failure = entity.getValue(FAILURE_PROPERTY);
        String imagePath = GREY_IMAGE_PATH;
        if (currentRunlife != null && targetRunLife != null) {
            float ratio = currentRunlife.floatValue() / targetRunLife.floatValue();
            if (ratio < 1 && (pull != null || failure != null))
                imagePath = RED_IMAGE_PATH;
            else if (ratio >= 1)
                imagePath = GREEN_IMAGE_PATH;
            else imagePath = YELLOW_IMAGE_PATH;
        }
        return imagePath;
    }

    @Subscribe("expandAllBtn")
    private void onExpandAllBtnClick(Button.ClickEvent event) {
        activitySetsTable.expandAll();
    }

    @Subscribe("collapseAllBtn")
    private void onCollapseAllBtnClick(Button.ClickEvent event) {
        activitySetsTable.collapseAll();
    }

    @Subscribe("refreshBtn")
    private void onRefreshBtnClick(Button.ClickEvent event) {
        activitySetDl.load();
    }


    @Subscribe("activitySetsTable.newInstall")
    private void onActivitySetsTableNewInstall(Action.ActionPerformedEvent event) {
        final ActivityInstallEdit screen = screenBuilders.editor(ActivityInstall.class, this)
                .withScreenClass(ActivityInstallEdit.class)
                .withOpenMode(OpenMode.NEW_TAB)
                .newEntity()
                .build();
        screen.addAfterCloseListener(afterCloseEvent -> {
            if (WINDOW_COMMIT_AND_CLOSE_ACTION.equals(afterCloseEvent.getCloseAction())) {
                final ActivityInstall activity = screen.getEditedEntity();
                final KeyValueEntity kvEntity = getKeyValueEntity(activity);
                activitySetDc.getMutableItems().add(kvEntity);
            }
        });
        screen.show();
    }

    private KeyValueEntity getKeyValueEntity(ActivityInstall activity) {
        final KeyValueEntity kvEntity = new KeyValueEntity();
        kvEntity.setValue("system", activity.getSystem());
        kvEntity.setIdName("systemId");
        kvEntity.setId(activity.getSystem().getId());
        kvEntity.setValue(COUNTRY_PROPERTY, activity.getCountry());
        kvEntity.setValue(CUSTOMER_PROPERTY, activity.getCustomer());
        kvEntity.setValue("contract", activity.getContract());
        kvEntity.setValue("contractType", activity.getContractType());
        kvEntity.setValue(WELL_PROPERTY, activity.getWell());
        kvEntity.setValue(INSTALL_PROPERTY, activity);
        kvEntity.setValue("installType", activity.getInstallType());
        kvEntity.setValue("installType", activity.getInstallType());
        kvEntity.setValue("targetRunLife", activity.getTargetRunLife());
        return kvEntity;
    }
}