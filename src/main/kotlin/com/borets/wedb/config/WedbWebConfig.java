package com.borets.wedb.config;

import com.haulmont.cuba.core.config.Config;
import com.haulmont.cuba.core.config.Property;
import com.haulmont.cuba.core.config.Source;
import com.haulmont.cuba.core.config.SourceType;
import com.haulmont.cuba.core.config.defaults.Default;

@Source(type = SourceType.DATABASE)
public interface WedbWebConfig extends Config {
    @Default("mainDash")
    @Property("wedb.dashboards.mainDashboardId")
    String getMainDashboardId();

    @Default("empty-dash")
    @Property("wedb.dashboards.emptyDashboardId")
    String getEmptyDashboardId();
}