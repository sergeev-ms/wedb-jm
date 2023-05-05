package com.borets.wedb.service;

import io.jmix.core.Entity;
import io.jmix.core.LoadContext;

import javax.annotation.Nullable;
import java.util.List;

public interface SystemDataService {
    String NAME = "wedb_SystemDataService";

    @Nullable
    <E extends Entity> E load(LoadContext<E> context, boolean disableAutoCalculation);

    <E extends Entity> List<E> loadList(LoadContext<E> context, boolean disableAutoCalculation);
}