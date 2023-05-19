package com.borets.wedb.service.report.mapper;

import com.borets.addon.mu.datatypes.Length;
import com.borets.wedb.entity.WellCasingDetail;
import com.borets.wedb.entity.WellTubingDetail;
import com.borets.wedb.entity.activities.ActivityInstall;
import com.borets.wedb.service.report.dto.DataFooter;
import com.borets.wedb.service.report.dto.DataHeader;
import com.haulmont.chile.core.datatypes.Datatype;
import com.haulmont.chile.core.datatypes.DatatypeRegistry;
import com.haulmont.cuba.core.global.AppBeans;
import io.jmix.core.metamodel.datatype.Datatype;
import org.mapstruct.*;

import java.util.List;
import java.util.Objects;

@Mapper(uses = GeoCoordinatesMapper.class)
public interface ActivityInstallToInstallationReportDataMapper extends ReportDataMapper {

    @InheritConfiguration
    @Mapping(target = "reportHeaderLine3", constant = "INSTALLATION REPORT")
    @Mapping(target = "crewLeader", source = "fsTechnician.name")
    @Mapping(target = "perforationTop", source = "geologyFluid.topPerfs", numberFormat = "#,##0.00 ft")
    DataHeader activityInstallToDataHeader(ActivityInstall activity);

    @InheritConfiguration
    DataFooter activityInstallToDataFooter(ActivityInstall activity);

    @AfterMapping
    default void mapConstructionDetails(ActivityInstall activity, @MappingTarget DataHeader dataHeader) {
        final DatatypeRegistry datatypeRegistry = AppBeans.get(DatatypeRegistry.NAME, DatatypeRegistry.class);
        final Datatype lengthDatatype = datatypeRegistry.get(Length.NAME);
        final List<WellCasingDetail> casingDetails = activity.getGeologyFluid().getCasingDetails();

        if (casingDetails != null && !casingDetails.isEmpty()) {
            casingDetails.stream()
                    .filter(wellCasingDetail -> Objects.equals(wellCasingDetail.getOrder(), 1)).findFirst()
                    .ifPresent(wellCasingDetail -> {
                        dataHeader.setCasing1size(wellCasingDetail.getCasingSize().getId());
                        dataHeader.setCasing1length(lengthDatatype.format(wellCasingDetail.getCasingLength()));
                    });
            casingDetails.stream()
                    .filter(wellCasingDetail -> Objects.equals(wellCasingDetail.getOrder(), 2)).findFirst()
                    .ifPresent(wellCasingDetail -> {
                        dataHeader.setCasing2size(wellCasingDetail.getCasingSize().getId());
                        dataHeader.setCasing2length(lengthDatatype.format(wellCasingDetail.getCasingLength()));
                    });
            casingDetails.stream()
                    .filter(wellCasingDetail -> Objects.equals(wellCasingDetail.getOrder(), 3)).findFirst()
                    .ifPresent(wellCasingDetail -> {
                        dataHeader.setCasing3size(wellCasingDetail.getCasingSize().getId());
                        dataHeader.setCasing3length(lengthDatatype.format(wellCasingDetail.getCasingLength()));
                    });
        } else {
            dataHeader.setCasing1size(activity.getGeologyFluid().getCasingSize().getId());
        }

        final List<WellTubingDetail> tubingDetails = activity.getGeologyFluid().getTubingDetails();

        if (tubingDetails != null && !tubingDetails.isEmpty()) {
            tubingDetails.stream()
                    .filter(wellTubingDetail -> Objects.equals(wellTubingDetail.getOrder(), 1)).findFirst()
                    .ifPresent(wellTubingDetail -> {
                        dataHeader.setTubing1size(wellTubingDetail.getTubeSize().getId());
                        dataHeader.setTubing1length(lengthDatatype.format(wellTubingDetail.getTubeLength()));
                    });
            tubingDetails.stream()
                    .filter(wellTubingDetail -> Objects.equals(wellTubingDetail.getOrder(), 2)).findFirst()
                    .ifPresent(wellTubingDetail -> {
                        dataHeader.setTubing2size(wellTubingDetail.getTubeSize().getId());
                        dataHeader.setTubing2length(lengthDatatype.format(wellTubingDetail.getTubeLength()));
                    });
            tubingDetails.stream()
                    .filter(wellTubingDetail -> Objects.equals(wellTubingDetail.getOrder(), 3)).findFirst()
                    .ifPresent(wellTubingDetail -> {
                        dataHeader.setTubing3size(wellTubingDetail.getTubeSize().getId());
                        dataHeader.setTubing3length(lengthDatatype.format(wellTubingDetail.getTubeLength()));
                    });
        } else {
            dataHeader.setTubing1size(activity.getGeologyFluid().getTubeSize().getId());
        }
    }
}
