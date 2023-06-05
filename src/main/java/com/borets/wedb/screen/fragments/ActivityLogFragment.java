package com.borets.wedb.screen.fragments;

import com.borets.wedb.entity.ActivityLog;
import com.borets.wedb.entity.activities.Activity;
import io.jmix.core.Messages;
import io.jmix.core.metamodel.datatype.DatatypeFormatter;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.AbstractAction;
import io.jmix.ui.component.Component;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.component.data.GroupInfo;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.screen.*;

import javax.inject.Inject;

@UiController("wedb_ActivityLogFragment")
@UiDescriptor("activity-log-fragment.xml")
public class ActivityLogFragment extends ScreenFragment {
    @Inject
    private Messages messages;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private DatatypeFormatter datatypeFormatter;

    @Inject
    private CollectionContainer<ActivityLog> activityLogsDc;
    @Inject
    private GroupTable<ActivityLog> logTable;

    private final static String GROUP_FORMATTER_TEMPLATE = "%s from %s";

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        logTable.setItemClickAction(new AbstractAction() {
            @Override
            public void actionPerform(Component component) {
                final ActivityLog item = activityLogsDc.getItem();
                screenBuilders.editor(Activity.class, getHostController())
                        .editEntity(item.getActivity())
                        .build()
                        .show();
            }
        });
    }

    @Install(to = "logTable", subject = "groupCellValueFormatter")
    private String logTableGroupCellValueFormatter(GroupTable.GroupCellContext<ActivityLog> context) {
        final GroupInfo groupInfo = context.getGroupInfo();
        final Activity activity = (Activity) groupInfo.getValue();
        final String type = messages.getMessage(activity.getTypeAct());
        return String.format(GROUP_FORMATTER_TEMPLATE, type, datatypeFormatter.formatDate(activity.getDateAct()));
    }
}