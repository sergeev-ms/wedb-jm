package com.borets.wedb.service.report.mapper;

import com.borets.addon.pn.entity.Part;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Customer;
import com.borets.wedb.entity.Employee;
import com.borets.wedb.entity.Manufacturer;
import com.borets.wedb.entity.Oilfield;
import com.borets.wedb.entity.Well;
import com.borets.wedb.entity.WellGeologyFluid;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.activities.ActivityInstall;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.entity.units.Unit;
import com.borets.wedb.service.report.dto.DataEquipmentRow;
import com.borets.wedb.service.report.dto.DataFooter;
import com.borets.wedb.service.report.dto.DataHeader;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import javax.annotation.processing.Generated;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
        value = "org.mapstruct.ap.MappingProcessor",
        date = "2023-05-03T11:54:19+0300"
)
@Component
public class ActivityInstallToInstallationReportDataMapperImpl implements ActivityInstallToInstallationReportDataMapper {

    @Autowired
    private GeoCoordinatesMapper geoCoordinatesMapper;

    @Override
    public DataHeader activityToDataHeader(Activity activity) {
        if (activity == null) {
            return null;
        }

        DataHeader dataHeader = new DataHeader();

        dataHeader.setInstallationNumber(activity.getNumberAct());
        dataHeader.setWellGpsLocationLat(geoCoordinatesMapper.mapLatCoords(activityWellWellCoordinateLatitude(activity)));
        dataHeader.setWellGpsLocationLong(geoCoordinatesMapper.mapLongCoords(activityWellWellCoordinateLongitude(activity)));
        dataHeader.setWell(activityWellWellName(activity));
        dataHeader.setCountry(activityCountryName(activity));
        if (activity.getDateAct() != null) {
            dataHeader.setReportDate(new SimpleDateFormat("yyyy-MM-dd").format(activity.getDateAct()));
        }
        dataHeader.setClient(activityCustomerName(activity));
        dataHeader.setField(activityWellOilfieldName(activity));

        dataHeader.setReportHeaderLine1("");
        dataHeader.setReportHeaderLine2("");
        dataHeader.setCrew1(activity.getCrew().stream().map(e -> e.getName()).findFirst().orElse(null));
        dataHeader.setCrew2(activity.getCrew().stream().map(e -> e.getName()).skip(1).findFirst().orElse(null));
        dataHeader.setCrew3(activity.getCrew().stream().map(e -> e.getName()).skip(2).findFirst().orElse(null));
        dataHeader.setCrew4(activity.getCrew().stream().map(e -> e.getName()).skip(3).findFirst().orElse(null));
        dataHeader.setClientName1(activity.getClientRepresentatives().stream().map(e -> e.getName()).findFirst().orElse(null));
        dataHeader.setClientName2(activity.getClientRepresentatives().stream().map(e -> e.getName()).skip(1).findFirst().orElse(null));
        dataHeader.setClientName3(activity.getClientRepresentatives().stream().map(e -> e.getName()).skip(2).findFirst().orElse(null));
        dataHeader.setClientPhone1(activity.getClientRepresentatives().stream().map(e -> e.getPhone()).findFirst().orElse(null));
        dataHeader.setClientPhone2(activity.getClientRepresentatives().stream().map(e -> e.getPhone()).skip(1).findFirst().orElse(null));
        dataHeader.setClientPhone3(activity.getClientRepresentatives().stream().map(e -> e.getPhone()).skip(2).findFirst().orElse(null));

        return dataHeader;
    }

    @Override
    public DataFooter activityToDataFooter(Activity activity) {
        if (activity == null) {
            return null;
        }

        DataFooter dataFooter = new DataFooter();

        dataFooter.setComments(activity.getComments());

        return dataFooter;
    }

    @Override
    public DataEquipmentRow systemUnitToDataEquipmentRow(SystemUnit systemUnit) {
        if (systemUnit == null) {
            return null;
        }

        DataEquipmentRow dataEquipmentRow = new DataEquipmentRow();

        dataEquipmentRow.setManufacturer(systemUnitUnitManufacturerName(systemUnit));
        dataEquipmentRow.setSerialNumber(systemUnitUnitSerialNumber(systemUnit));
        dataEquipmentRow.setPartNumber(systemUnitUnitPartNumberWtPartNumber(systemUnit));
        dataEquipmentRow.setDescription(systemUnitUnitPartDescription(systemUnit));
        dataEquipmentRow.setOwned(map(systemUnit.getOwner()));
        dataEquipmentRow.setSeries(mapPartSizeToSeries(systemUnitUnitPartNumber(systemUnit)));
        dataEquipmentRow.setItem(map(systemUnit));

        dataEquipmentRow.setCondition(systemUnit.getCondition().toString());
        dataEquipmentRow.setItemComments("");
        dataEquipmentRow.setQty("");

        return dataEquipmentRow;
    }

    @Override
    public DataHeader activityInstallToDataHeader(ActivityInstall activity) {
        if (activity == null) {
            return null;
        }

        DataHeader dataHeader = new DataHeader();

        dataHeader.setCrewLeader(activityFsTechnicianName(activity));
        BigDecimal topPerfs = activityGeologyFluidTopPerfs(activity);
        if (topPerfs != null) {
            dataHeader.setPerforationTop(createDecimalFormat("#,##0.00 ft").format(topPerfs));
        }
        dataHeader.setInstallationNumber(activity.getNumberAct());
        dataHeader.setWellGpsLocationLat(geoCoordinatesMapper.mapLatCoords(activityWellWellCoordinateLatitude1(activity)));
        dataHeader.setWellGpsLocationLong(geoCoordinatesMapper.mapLongCoords(activityWellWellCoordinateLongitude1(activity)));
        dataHeader.setWell(activityWellWellName1(activity));
        dataHeader.setCountry(activityCountryName1(activity));
        if (activity.getDateAct() != null) {
            dataHeader.setReportDate(new SimpleDateFormat("yyyy-MM-dd").format(activity.getDateAct()));
        }
        dataHeader.setClient(activityCustomerName1(activity));
        dataHeader.setField(activityWellOilfieldName1(activity));

        dataHeader.setReportHeaderLine3("INSTALLATION REPORT");
        dataHeader.setReportHeaderLine1("");
        dataHeader.setReportHeaderLine2("");
        dataHeader.setCrew1(activity.getCrew().stream().map(e -> e.getName()).findFirst().orElse(null));
        dataHeader.setCrew2(activity.getCrew().stream().map(e -> e.getName()).skip(1).findFirst().orElse(null));
        dataHeader.setCrew3(activity.getCrew().stream().map(e -> e.getName()).skip(2).findFirst().orElse(null));
        dataHeader.setCrew4(activity.getCrew().stream().map(e -> e.getName()).skip(3).findFirst().orElse(null));
        dataHeader.setClientName1(activity.getClientRepresentatives().stream().map(e -> e.getName()).findFirst().orElse(null));
        dataHeader.setClientName2(activity.getClientRepresentatives().stream().map(e -> e.getName()).skip(1).findFirst().orElse(null));
        dataHeader.setClientName3(activity.getClientRepresentatives().stream().map(e -> e.getName()).skip(2).findFirst().orElse(null));
        dataHeader.setClientPhone1(activity.getClientRepresentatives().stream().map(e -> e.getPhone()).findFirst().orElse(null));
        dataHeader.setClientPhone2(activity.getClientRepresentatives().stream().map(e -> e.getPhone()).skip(1).findFirst().orElse(null));
        dataHeader.setClientPhone3(activity.getClientRepresentatives().stream().map(e -> e.getPhone()).skip(2).findFirst().orElse(null));

        mapConstructionDetails(activity, dataHeader);

        return dataHeader;
    }

    @Override
    public DataFooter activityInstallToDataFooter(ActivityInstall activity) {
        if (activity == null) {
            return null;
        }

        DataFooter dataFooter = new DataFooter();

        dataFooter.setComments(activity.getComments());

        return dataFooter;
    }

    private DecimalFormat createDecimalFormat(String numberFormat) {

        DecimalFormat df = new DecimalFormat(numberFormat);
        df.setParseBigDecimal(true);
        return df;
    }

    private BigDecimal activityWellWellCoordinateLatitude(Activity activity) {
        if (activity == null) {
            return null;
        }
        Well well = activity.getWell();
        if (well == null) {
            return null;
        }
        BigDecimal wellCoordinateLatitude = well.getWellCoordinateLatitude();
        if (wellCoordinateLatitude == null) {
            return null;
        }
        return wellCoordinateLatitude;
    }

    private BigDecimal activityWellWellCoordinateLongitude(Activity activity) {
        if (activity == null) {
            return null;
        }
        Well well = activity.getWell();
        if (well == null) {
            return null;
        }
        BigDecimal wellCoordinateLongitude = well.getWellCoordinateLongitude();
        if (wellCoordinateLongitude == null) {
            return null;
        }
        return wellCoordinateLongitude;
    }

    private String activityWellWellName(Activity activity) {
        if (activity == null) {
            return null;
        }
        Well well = activity.getWell();
        if (well == null) {
            return null;
        }
        String wellName = well.getWellName();
        if (wellName == null) {
            return null;
        }
        return wellName;
    }

    private String activityCountryName(Activity activity) {
        if (activity == null) {
            return null;
        }
        CountryExt country = activity.getCountry();
        if (country == null) {
            return null;
        }
        String name = country.getName();
        if (name == null) {
            return null;
        }
        return name;
    }

    private String activityCustomerName(Activity activity) {
        if (activity == null) {
            return null;
        }
        Customer customer = activity.getCustomer();
        if (customer == null) {
            return null;
        }
        String name = customer.getName();
        if (name == null) {
            return null;
        }
        return name;
    }

    private String activityWellOilfieldName(Activity activity) {
        if (activity == null) {
            return null;
        }
        Well well = activity.getWell();
        if (well == null) {
            return null;
        }
        Oilfield oilfield = well.getOilfield();
        if (oilfield == null) {
            return null;
        }
        String name = oilfield.getName();
        if (name == null) {
            return null;
        }
        return name;
    }

    private String systemUnitUnitManufacturerName(SystemUnit systemUnit) {
        if (systemUnit == null) {
            return null;
        }
        Unit unit = systemUnit.getUnit();
        if (unit == null) {
            return null;
        }
        Manufacturer manufacturer = unit.getManufacturer();
        if (manufacturer == null) {
            return null;
        }
        String name = manufacturer.getName();
        if (name == null) {
            return null;
        }
        return name;
    }

    private String systemUnitUnitSerialNumber(SystemUnit systemUnit) {
        if (systemUnit == null) {
            return null;
        }
        Unit unit = systemUnit.getUnit();
        if (unit == null) {
            return null;
        }
        String serialNumber = unit.getSerialNumber();
        if (serialNumber == null) {
            return null;
        }
        return serialNumber;
    }

    private String systemUnitUnitPartNumberWtPartNumber(SystemUnit systemUnit) {
        if (systemUnit == null) {
            return null;
        }
        Unit unit = systemUnit.getUnit();
        if (unit == null) {
            return null;
        }
        Part partNumber = unit.getPartNumber();
        if (partNumber == null) {
            return null;
        }
        String wtPartNumber = partNumber.getWtPartNumber();
        if (wtPartNumber == null) {
            return null;
        }
        return wtPartNumber;
    }

    private String systemUnitUnitPartDescription(SystemUnit systemUnit) {
        if (systemUnit == null) {
            return null;
        }
        Unit unit = systemUnit.getUnit();
        if (unit == null) {
            return null;
        }
        String partDescription = unit.getPartDescription();
        if (partDescription == null) {
            return null;
        }
        return partDescription;
    }

    private Part systemUnitUnitPartNumber(SystemUnit systemUnit) {
        if (systemUnit == null) {
            return null;
        }
        Unit unit = systemUnit.getUnit();
        if (unit == null) {
            return null;
        }
        Part partNumber = unit.getPartNumber();
        if (partNumber == null) {
            return null;
        }
        return partNumber;
    }

    private String activityFsTechnicianName(ActivityInstall activityInstall) {
        if (activityInstall == null) {
            return null;
        }
        Employee fsTechnician = activityInstall.getFsTechnician();
        if (fsTechnician == null) {
            return null;
        }
        String name = fsTechnician.getName();
        if (name == null) {
            return null;
        }
        return name;
    }

    private BigDecimal activityGeologyFluidTopPerfs(ActivityInstall activityInstall) {
        if (activityInstall == null) {
            return null;
        }
        WellGeologyFluid geologyFluid = activityInstall.getGeologyFluid();
        if (geologyFluid == null) {
            return null;
        }
        BigDecimal topPerfs = geologyFluid.getTopPerfs();
        if (topPerfs == null) {
            return null;
        }
        return topPerfs;
    }

    private BigDecimal activityWellWellCoordinateLatitude1(ActivityInstall activityInstall) {
        if (activityInstall == null) {
            return null;
        }
        Well well = activityInstall.getWell();
        if (well == null) {
            return null;
        }
        BigDecimal wellCoordinateLatitude = well.getWellCoordinateLatitude();
        if (wellCoordinateLatitude == null) {
            return null;
        }
        return wellCoordinateLatitude;
    }

    private BigDecimal activityWellWellCoordinateLongitude1(ActivityInstall activityInstall) {
        if (activityInstall == null) {
            return null;
        }
        Well well = activityInstall.getWell();
        if (well == null) {
            return null;
        }
        BigDecimal wellCoordinateLongitude = well.getWellCoordinateLongitude();
        if (wellCoordinateLongitude == null) {
            return null;
        }
        return wellCoordinateLongitude;
    }

    private String activityWellWellName1(ActivityInstall activityInstall) {
        if (activityInstall == null) {
            return null;
        }
        Well well = activityInstall.getWell();
        if (well == null) {
            return null;
        }
        String wellName = well.getWellName();
        if (wellName == null) {
            return null;
        }
        return wellName;
    }

    private String activityCountryName1(ActivityInstall activityInstall) {
        if (activityInstall == null) {
            return null;
        }
        CountryExt country = activityInstall.getCountry();
        if (country == null) {
            return null;
        }
        String name = country.getName();
        if (name == null) {
            return null;
        }
        return name;
    }

    private String activityCustomerName1(ActivityInstall activityInstall) {
        if (activityInstall == null) {
            return null;
        }
        Customer customer = activityInstall.getCustomer();
        if (customer == null) {
            return null;
        }
        String name = customer.getName();
        if (name == null) {
            return null;
        }
        return name;
    }

    private String activityWellOilfieldName1(ActivityInstall activityInstall) {
        if (activityInstall == null) {
            return null;
        }
        Well well = activityInstall.getWell();
        if (well == null) {
            return null;
        }
        Oilfield oilfield = well.getOilfield();
        if (oilfield == null) {
            return null;
        }
        String name = oilfield.getName();
        if (name == null) {
            return null;
        }
        return name;
    }
}
