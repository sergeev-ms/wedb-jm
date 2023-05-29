package com.borets.wedb.service;

import com.haulmont.cuba.core.global.LoadContext;
import io.jmix.core.Entity;

import javax.annotation.Nullable;
import java.util.List;

public interface SystemDataService {
    String NAME = "wedb_SystemDataService";

    @Nullable
    <E extends Entity> E load(LoadContext<E> context, boolean disableAutoCalculation);

    <E extends Entity> List<E> loadList(LoadContext<E> context, boolean disableAutoCalculation);
}