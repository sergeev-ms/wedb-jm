package com.borets.wedb.service.report.mapper;

import com.borets.wedb.entity.activities.ActivityPull;
import com.borets.wedb.service.report.dto.DataFooter;
import com.borets.wedb.service.report.dto.DataHeader;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(uses = GeoCoordinatesMapper.class, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ActivityPullToPullReportDataMapper extends ReportDataMapper {

    @InheritConfiguration
    @Mapping(target = "reportHeaderLine3", constant = "PULL REPORT")
    @Mapping(target = "crewLeader", source = "fsTechnician.name")
    @Mapping(target = "tubing1Comments", constant = "")
    @Mapping(target = "tubing2Comments", constant = "")
    @Mapping(target = "tubing3Comments", constant = "")
    DataHeader activityPullToDataHeader(ActivityPull activity);

    @InheritConfiguration
    DataFooter activityPullToDataFooter(ActivityPull activity);

}
