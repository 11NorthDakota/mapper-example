package ru.atc.mapperexample.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import ru.atc.mapperexample.data.MyFriendHome;
import ru.atc.mapperexample.data.MyHome;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface HomeMapper {

    @Mapping(target = "bathroomInfo.shower", source = "myHome.bathroomInfo.shower")
    @Mapping(target = "bathroomInfo.nightstand", source = "nightstand")
    @Mapping(target = "bathroomInfo.sink", source = "sink")
    MyFriendHome toMyFriendHome(MyHome myHome, String nightstand, String sink);

}
