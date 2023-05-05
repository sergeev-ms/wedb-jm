package com.borets.wedb.web.screens.widgets.lastactivities;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.activities.ActivityPull;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import com.haulmont.cuba.gui.components.AbstractFrame;
import com.haulmont.cuba.gui.data.CollectionDatasource;
import io.jmix.core.common.util.ParamsMap;
import io.jmix.ui.WindowParam;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static com.borets.wedb.web.screens.widgets.lastactivities.LastPullReasonsWidget.CAPTION;

@DashboardWidget(name = CAPTION)
public class LastPullReasonsWidget extends AbstractFrame {
    public static final String CAPTION = "LastPullReasons";

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @Inject
    private CollectionDatasource<ActivityPull, UUID> pullDs;

    @Override
    public void init(Map<String, Object> params) {
        super.init(params);

//        final Country parameter = countries.get(0);

        pullDs.refresh(ParamsMap.of("countries", countries, "state", ActivityStatus.APPROVED));


    }
}