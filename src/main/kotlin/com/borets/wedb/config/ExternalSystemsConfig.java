package com.borets.wedb.config;

import com.haulmont.cuba.core.config.Config;
import com.haulmont.cuba.core.config.Property;
import com.haulmont.cuba.core.config.Source;
import com.haulmont.cuba.core.config.SourceType;
import com.haulmont.cuba.core.config.defaults.Default;


@Source(type = SourceType.DATABASE)
public interface ExternalSystemsConfig extends Config {
    @Property("wedb.ehsSearchLinkTemplate")
    @Default("https://borets.ehsinsight.com/site#/entity/QualityEvent/list/view=AllForms&page=1&pagesize=20&sort=&search=%s")
    String getEhsSearchLink();
}
