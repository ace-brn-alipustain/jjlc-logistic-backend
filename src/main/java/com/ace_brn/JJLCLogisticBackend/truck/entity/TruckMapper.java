package com.ace_brn.JJLCLogisticBackend.truck.entity;


import com.ace_brn.JJLCLogisticBackend.truck.command.CreateTruckCommand;
import org.mapstruct.Mapper;

import java.util.UUID;


@Mapper(componentModel = "spring")
public interface TruckMapper {

    default TruckEntity toEntity(CreateTruckCommand command){
        UUID truckId = UUID.randomUUID();
        TruckEntity truck=TruckEntity.builder()
                .truckId(truckId)
                .plateNumber(command.plateNumber())
                .truckType(command.truckType())
                .registrationDate(command.registrationDate())
                .registrationDate(command.or_ExpirationDate())
                .build();
        return  truck;
    }


}
