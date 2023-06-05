package com.borets.wedb.screen.widgets.wellaverage;

import com.borets.wedb.entity.CountryExt;
import io.jmix.core.DataManager;
import io.jmix.core.TimeSource;
import io.jmix.core.entity.KeyValueEntity;
import io.jmix.dashboardsui.annotation.DashboardWidget;
import io.jmix.dashboardsui.annotation.WidgetParam;
import io.jmix.ui.WindowParam;
import io.jmix.ui.model.KeyValueCollectionContainer;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.springframework.beans.factory.annotation.Autowired;

import javax.inject.Inject;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import static com.borets.wedb.screen.widgets.wellaverage.WellAverageWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_WellAverageWidget")
@UiDescriptor("well-average-widget.xml")
public class WellAverageWidget extends ScreenFragment {
    public static final String CAPTION = "WellAverage";
    @Inject
    private DataManager dataManager;

    @Autowired
    private KeyValueCollectionContainer averageDc;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;
    private Date today;
    private Date yearBefore;
    @Inject
    private TimeSource timeSource;

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        initParams();

        processAveragePumps();
        processAverageStages();
        processAverageMotors();
        processAverageSettingDepth();
    }


    private void processAverageSettingDepth() {
        final KeyValueEntity kve = dataManager.loadValues(
                        "select 'Average Setting Depth, m' as indicatorName, avg(a.settingDepth) as qty " +
                                "from wedb$ActivityInstall a " +
                                "where a.country.id in :countries " +
                                "and a.state = @enum(com.borets.wedb.entity.enums.ActivityStatus.APPROVED) " +
                                "and a.dateAct between :startDate and :endDate ")
                .parameter("countries", countries)
                .parameter("startDate", yearBefore)
                .parameter("endDate", today)
                .properties("indicatorName", "value")
                .one();

        averageDc.getMutableItems().add(kve);
    }


    private void processAverageMotors() {
        final List<KeyValueEntity> list = dataManager.loadValues("select count(m) as qty " +
                        "from wedb$UnitMotor m join m.systems s " +
                        "where s.country.id in :countries and s.dateInstall between :startDate and :endDate " +
                        "group by s")
                .parameter("countries", countries)
                .parameter("startDate", yearBefore)
                .parameter("endDate", today)
                .properties("qty")
                .list();
        final double average = list.stream().mapToLong(value -> value.getValue("qty")).average().orElse(0);
        final KeyValueEntity kve = new KeyValueEntity();
        kve.setValue("indicatorName", "Motors on Well");
        kve.setValue("value", average);
        averageDc.getMutableItems().add(kve);
    }

    private void processAverageStages() {
        final KeyValueEntity kve = dataManager.loadValues("select 'Stages on Well' as indicatorName" +
                        ", avg(a.system.stageQnty) as val " +
                        "from wedb$ActivityInstall a " +
                        "where a.country.id in :countries and a.dateAct between :startDate and :endDate " +
                        "and a.state = @enum(com.borets.wedb.entity.enums.ActivityStatus.APPROVED) ")
                .parameter("countries", countries)
                .parameter("startDate", yearBefore)
                .parameter("endDate", today)
                .properties("indicatorName", "value")
                .one();
        averageDc.getMutableItems().add(kve);
    }

    private void processAveragePumps() {
        final List<KeyValueEntity> list = dataManager.loadValues("select count(p) as qty " +
                        "from wedb$UnitPump p join p.systems s " +
                        "where s.dateInstall between :startDate and :endDate " +
                        "and p.country.id in :countries " +
                        "group by s")
                .parameter("countries", countries)
                .parameter("startDate", yearBefore)
                .parameter("endDate", today)
                .properties("qty")
                .list();
        final double average = list.stream().mapToLong(value -> value.getValue("qty")).average().orElse(0);
        final KeyValueEntity kve = new KeyValueEntity();
        kve.setValue("indicatorName", "Pumps on Well");
        kve.setValue("value", average);
        averageDc.getMutableItems().add(kve);
    }

    private void initParams() {
        today = timeSource.currentTimestamp();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.YEAR, -1);
        yearBefore = calendar.getTime();
    }
}