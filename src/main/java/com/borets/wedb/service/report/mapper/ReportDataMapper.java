package com.borets.wedb.service.report.mapper;

import com.borets.addons.pna.entity.*;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.enums.UnitOwner;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.service.report.dto.DataEquipmentRow;
import com.borets.wedb.service.report.dto.DataFooter;
import com.borets.wedb.service.report.dto.DataHeader;
import com.haulmont.cuba.core.global.AppBeans;
import io.jmix.core.Messages;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(uses = GeoCoordinatesMapper.class, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ReportDataMapper {

    @Mapping(target = "reportHeaderLine1", constant = "")
    @Mapping(target = "reportHeaderLine2", constant = "")
    @Mapping(target = "installationNumber", source = "numberAct")
    @Mapping(target = "wellGpsLocationLat", source = "well.wellCoordinateLatitude", qualifiedByName = "GeoCoordinatesFormatterLat")
    @Mapping(target = "wellGpsLocationLong", source = "well.wellCoordinateLongitude", qualifiedByName = "GeoCoordinatesFormatterLong")
    @Mapping(target = "well", source = "well.wellName")
    @Mapping(target = "country", source = "country.name")
    @Mapping(target = "reportDate", source = "dateAct", dateFormat = "yyyy-MM-dd")
    @Mapping(target = "client", source = "customer.name")
    @Mapping(target = "field", source = "well.oilfield.name")
    @Mapping(target = "crew1", expression = "java(activity.getCrew().stream().map(e -> e.getName()).findFirst().orElse(null))")
    @Mapping(target = "crew2", expression = "java(activity.getCrew().stream().map(e -> e.getName()).skip(1).findFirst().orElse(null))")
    @Mapping(target = "crew3", expression = "java(activity.getCrew().stream().map(e -> e.getName()).skip(2).findFirst().orElse(null))")
    @Mapping(target = "crew4", expression = "java(activity.getCrew().stream().map(e -> e.getName()).skip(3).findFirst().orElse(null))")

    @Mapping(target = "clientName1", expression = "java(activity.getClientRepresentatives().stream().map(e -> e.getName()).findFirst().orElse(null))")
    @Mapping(target = "clientName2", expression = "java(activity.getClientRepresentatives().stream().map(e -> e.getName()).skip(1).findFirst().orElse(null))")
    @Mapping(target = "clientName3", expression = "java(activity.getClientRepresentatives().stream().map(e -> e.getName()).skip(2).findFirst().orElse(null))")
    @Mapping(target = "clientPhone1", expression = "java(activity.getClientRepresentatives().stream().map(e -> e.getPhone()).findFirst().orElse(null))")
    @Mapping(target = "clientPhone2", expression = "java(activity.getClientRepresentatives().stream().map(e -> e.getPhone()).skip(1).findFirst().orElse(null))")
    @Mapping(target = "clientPhone3", expression = "java(activity.getClientRepresentatives().stream().map(e -> e.getPhone()).skip(2).findFirst().orElse(null))")
    DataHeader activityToDataHeader(Activity activity);

    @Mapping(target = "comments", source = "comments")
    DataFooter activityToDataFooter(Activity activity);

    @Mapping(target = "manufacturer", source = "unit.manufacturer.name")
    @Mapping(target = "serialNumber", source = "unit.serialNumber")
    @Mapping(target = "partNumber", source = "unit.partNumber.wtPartNumber")
    @Mapping(target = "description", source = "unit.partDescription")
    @Mapping(target = "condition", expression = "java(systemUnit.getCondition().toString())")
    @Mapping(target = "owned", source = "owner")
    @Mapping(target = "series", source = "unit.partNumber")
    @Mapping(target = "item", source = ".")
    @Mapping(target = "itemComments", constant = "") // TODO
    @Mapping(target = "qty", constant = "")
        // TODO
    DataEquipmentRow systemUnitToDataEquipmentRow(SystemUnit systemUnit);

    default String map(SystemUnit systemUnit) {
        Messages messages = AppBeans.get(Messages.class);
        return messages.getMessage(PartType.class, PartType.class.getSimpleName() + "." + systemUnit.getUnit().getUnitType().toString());
    }

    default String map(UnitOwner unitOwner) {
        if (unitOwner == null) return "";
        switch (unitOwner) {
            case BORETS:
                return "B";
            case CLIENT:
                return "Cl";
            case COMPETITOR:
                return "Comp";
            case PARTNER:
                return "P";
            case JOINT_VENTURE:
                return "JV";
            default:
                return "";
        }
    }

    default String mapPartSizeToSeries(Part part) {
        try {
            // TODO check correct X in paramX method calls!
            if (part instanceof PartBoltDischargeHead) return ((PartBoltDischargeHead) part).getParam1();
            if (part instanceof PartBoltIntake) return ((PartBoltIntake) part).getParam1();
            if (part instanceof PartCable) return ((PartCable) part).getParam1();
            if (part instanceof PartDrive) return ((PartDrive) part).getParam2();
            if (part instanceof PartGC) return ((PartGC) part).getParam1();
            if (part instanceof PartGH) return ((PartGH) part).getParam1();
            if (part instanceof PartGS) return ((PartGS) part).getParam1();
            if (part instanceof PartMLE) return ((PartMLE) part).getParam1();
            if (part instanceof PartMotor) return ((PartMotor) part).getParam1();
            if (part instanceof PartMotorSeal) return ((PartMotorSeal) part).getParam1();
            if (part instanceof PartOther) return "";
            if (part instanceof PartPump) return ((PartPump) part).getParam1();
            if (part instanceof PartSensor) return ((PartSensor) part).getParam1();
            if (part instanceof PartUMB) return "";
            if (part instanceof PartXFMR) return ((PartXFMR) part).getParam2();
        } catch (Exception ignored) {
        }
        return "";
    }
}
