package com.borets.wedb.service;

import com.borets.wedb.entity.units.Unit;
import com.borets.wedb.listeners.entity.UnitEntityListener;
import com.haulmont.cuba.core.global.DataManager;
import io.jmix.core.LoadContext;
import org.springframework.stereotype.Service;

import javax.annotation.Nullable;
import javax.inject.Inject;
import java.util.List;


@Service(UnitDataService.NAME)
public class UnitDataServiceBean<E extends Unit> implements UnitDataService<E> {
    @Inject
    private UnitEntityListener unitEntityListener;
    @Inject
    private DataManager dataManager;

    @Nullable
    @Override
    public E load(LoadContext<E> context, boolean calculateTransient) {
        unitEntityListener.setCalculateTransient(calculateTransient);
        try {
            return dataManager.load(context);
        } finally {
            unitEntityListener.setCalculateTransient(false);
        }
    }

    @Override
    public List<E> loadList(LoadContext<E> context, boolean calculateTransient) {
        unitEntityListener.setCalculateTransient(calculateTransient);
        try {
            return dataManager.loadList(context);
        } finally {
            unitEntityListener.setCalculateTransient(false);
        }
    }
}