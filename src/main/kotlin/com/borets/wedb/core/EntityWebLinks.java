package com.borets.wedb.core;

import com.haulmont.chile.core.model.MetaClass;
import com.haulmont.cuba.core.global.GlobalConfig;
import io.jmix.core.Entity;
import io.jmix.core.Metadata;
import org.springframework.stereotype.Component;

import javax.inject.Inject;


@Component(EntityWebLinks.NAME)
public class EntityWebLinks {
    public static final String NAME = "wedb_EntityWebLinks";
    public static final String EDIT_LINK_TEMPLATE = "%s/open?screen=%s.edit&item=%s-%s";
    @Inject
    private Metadata metadata;
    @Inject
    private GlobalConfig globalConfig;

    public String getEditLink(Entity entity) {
        final String webAppUrl = globalConfig.getWebAppUrl();
        final MetaClass metaClass = metadata.getClassNN(entity.getClass());

        return String.format(EDIT_LINK_TEMPLATE, webAppUrl, metaClass.toString(), metaClass.toString(), entity.getId().toString());
    }
}