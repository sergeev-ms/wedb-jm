package com.borets.wedb.config;

import com.haulmont.cuba.core.config.Config;
import com.haulmont.cuba.core.config.Property;
import com.haulmont.cuba.core.config.Source;
import com.haulmont.cuba.core.config.SourceType;
import com.haulmont.cuba.core.config.defaults.Default;

/**
 * Configuration parameters interface used for storing template codes.
 */
@Source(type = SourceType.DATABASE)
public interface EmailTemplateConfig extends Config {
    @Default("trackerTemplate")
    @Property("wedb.emailTemplates.templates.trackingTemplateCode")
    String getTrackingEmailTemplateCode();

    @Default("trackerExpiredTemplate")
    @Property("wedb.emailTemplates.templates.trackingExpiredTemplateCode")
    String getTrackingExpiredTemplateCode();
}