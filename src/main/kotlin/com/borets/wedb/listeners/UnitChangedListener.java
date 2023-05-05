package com.borets.wedb.listeners;

import com.borets.addon.pn.entity.Part;
import com.borets.wedb.config.WedbGlobalConfig;
import com.borets.wedb.entity.enums.*;
import com.borets.wedb.entity.system.MotorSize;
import com.borets.wedb.entity.system.PumpFlowrate;
import com.borets.wedb.entity.system.PumpSize;
import com.borets.wedb.entity.units.Unit;
import com.borets.wedb.entity.units.UnitMotor;
import com.borets.wedb.entity.units.UnitMotorSeal;
import com.borets.wedb.entity.units.UnitPump;
import com.borets.wedb.helper.UnitPartLinks;
import com.haulmont.cuba.core.TransactionalDataManager;
import com.haulmont.cuba.core.app.events.EntityChangedEvent;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import javax.inject.Inject;
import java.util.Map;
import java.util.UUID;

@Component("wedb_UnitChangedListener")
public class UnitChangedListener {

    @Inject
    private TransactionalDataManager txDataManager;
    @Inject
    private WedbGlobalConfig wedbGlobalConfig;
    @Inject
    private Logger log;


    @Order(Ordered.LOWEST_PRECEDENCE - 1000)
    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void beforeCommit(EntityChangedEvent<? extends Unit, UUID> event) {
        log.info("Unit:beforeCommit {} _started_ for {}", event.getType().name(), event.getEntityId());
        switch (event.getType()) {
            case DELETED:
                return;
            case CREATED:
            case UPDATED: {
                if (event.getChanges().isChanged("partNumber") ||
                        event.getChanges().isChanged("manufacturer")) {
                    log.info("Unit:beforeCommit partNumber or manufacturer was changed");
                    Unit unit = txDataManager.load(event.getEntityId())
                            .view("unitChangedListener-view")
                            .one();
                    setFieldValues(unit);
                    txDataManager.save(unit);
                }
            }
            break;
        }
        log.info("Unit:beforeCommit {} _finished_ for {}", event.getType().name(), event.getEntityId());
    }

    private void setFieldValues(Unit unit) {

        if (!unit.getManufacturer().getId().equals(wedbGlobalConfig.getBoretsManufacturerId()))
            return;
        Part part = unit.getPartNumber();
        if (part == null)
            return;

        final Map<String, String> unitPartAttrNamesMap = UnitPartLinks.getUnitPartAttrNamesMap(unit.getClass());
        if (unitPartAttrNamesMap == null)
            return;
        for (Map.Entry<String, String> entry : unitPartAttrNamesMap.entrySet()) {
            String unitAttrName = entry.getKey();
            String partNumberAttrName = entry.getValue();
            unit.setValue(unitAttrName, part.getValue(partNumberAttrName), true);
        }
        final String systemType = part.getSystemType();
        if (systemType != null)
            unit.setSystemType(SystemType.fromId(systemType.toUpperCase()));

        if (unit instanceof UnitPump) {
            final String assemblyType = StringUtils.trimToNull(part.getValue("param11"));
            if (assemblyType != null)
                ((UnitPump) unit).setAssemblyType(PumpAssemblyType.fromId(assemblyType.toUpperCase()));
            final String size = StringUtils.trimToNull(part.getValue("param1"));
            if (size != null) {
                txDataManager.load(PumpSize.class)
                        .query("select e from wedb_PumpSize e where e.code = :code")
                        .parameter("code", size)
                        .optional()
                        .ifPresent(((UnitPump) unit)::setUnitSize);
            }
            final String flowrate = StringUtils.trimToNull(part.getValue("param2"));
            if (flowrate != null) {
                txDataManager.load(PumpFlowrate.class)
                        .query("select e from wedb_PumpFlowrate e where e.code = :code")
                        .parameter("code", flowrate)
                        .optional()
                        .ifPresent(((UnitPump) unit)::setFlowrate);
            }

        }
        if (unit instanceof UnitMotor) {
            final String motorType = part.getValue("param11");
            if (motorType != null)
                ((UnitMotor) unit).setMotorType(MotorType.fromId(motorType.toUpperCase()));
            final String size = StringUtils.trimToNull(part.getValue("param1"));
            if (size != null) {
                txDataManager.load(MotorSize.class)
                        .query("select e from wedb_MotorSize e where e.code = :code")
                        .parameter("code", size)
                        .optional()
                        .ifPresent(((UnitMotor) unit)::setUnitSize);
            }
        }
        if (unit instanceof UnitMotorSeal) {
            final String sealLoadCapability = StringUtils.trimToNull(part.getValue("param3"));
            if (sealLoadCapability != null)
                ((UnitMotorSeal) unit).setCapability(MotorSealLoadCapability.fromId(sealLoadCapability.toUpperCase()));

            final String sealConfiguration = StringUtils.trimToNull(part.getValue("param8"));
            if (sealConfiguration != null)
                ((UnitMotorSeal) unit).setConfiguration(MotorSealConfiguration.fromId(sealConfiguration.toUpperCase()));
        }
    }
}