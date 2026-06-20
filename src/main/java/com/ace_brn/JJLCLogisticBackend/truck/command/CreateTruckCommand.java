package com.ace_brn.JJLCLogisticBackend.truck.command;

import com.ace_brn.JJLCLogisticBackend.truck.entity.TruckType;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateTruckCommand(


        String plateNumber,
        LocalDateTime registrationDate,
        LocalDateTime or_ExpirationDate,
        TruckType truckType

) {
}
