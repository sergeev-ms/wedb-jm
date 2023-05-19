package com.borets.wedb.service;

import com.borets.wedb.listeners.entity.SystemEntityListener;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.LoadContext;
import io.jmix.core.Entity;
import org.springframework.stereotype.Service;

import javax.annotation.Nullable;
import javax.inject.Inject;
import java.util.List;

@Service(SystemDataService.NAME)
public class SystemDataServiceBean implements SystemDataService {

    @Inject
    private DataManager dataManager;

    @Inject
    private SystemEntityListener systemEntityListener;


    @Nullable
    @Override
    public <E extends Entity> E load(LoadContext<E> context, boolean disableAutoCalculation) {
        systemEntityListener.setDisableAutoCalcAttribute(disableAutoCalculation);
        try {
            return dataManager.load(context);
        } finally {
            systemEntityListener.setDisableAutoCalcAttribute(false);
        }
    }

    @Override
    public <E extends Entity> List<E> loadList(LoadContext<E> context, boolean disableAutoCalculation) {
        systemEntityListener.setDisableAutoCalcAttribute(disableAutoCalculation);
        try {
            return dataManager.loadList(context);
        } finally {
            systemEntityListener.setDisableAutoCalcAttribute(false);
        }
    }
}
