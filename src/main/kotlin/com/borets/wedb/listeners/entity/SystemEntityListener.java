package com.borets.wedb.listeners.entity;

import com.borets.wedb.core.beans.CalculateRunlifeBean;
import com.borets.wedb.entity.system.System;
import com.haulmont.cuba.core.EntityManager;
import com.haulmont.cuba.core.listener.BeforeDetachEntityListener;
import org.apache.commons.lang3.BooleanUtils;
import org.springframework.stereotype.Component;

import javax.inject.Inject;

@Component(SystemEntityListener.NAME)
public class SystemEntityListener implements BeforeDetachEntityListener<System> {
    public static final String NAME = "wedb_SystemEntityListener";
    @Inject
    private CalculateRunlifeBean calculateRunlifeBean;

    private final ThreadLocal<Boolean> disableAutoCalcAttribute = new ThreadLocal<>();

    @Override
    public void onBeforeDetach(System system, EntityManager entityManager) {
        Boolean val = disableAutoCalcAttribute.get();
        if (BooleanUtils.isNotTrue(val)) {
            final int currentRunlife = calculateRunlifeBean.getCurrentRunlife(system);
            system.setCrl(currentRunlife);
        }
    }

    public void setDisableAutoCalcAttribute(boolean disableAutoCalculation) {
        disableAutoCalcAttribute.set(disableAutoCalculation);
    }
}