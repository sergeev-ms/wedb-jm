package com.borets.wedb.service;

import com.borets.wedb.entity.units.Unit;
import io.jmix.core.LoadContext;

import javax.annotation.Nullable;
import java.util.List;

public interface UnitDataService<E extends Unit> {
    String NAME = "wedb_UnitDataService";

    @Nullable
    E load(LoadContext<E> context, boolean calculateTransient);

    List<E> loadList(LoadContext<E> context, boolean calculateTransient);
}