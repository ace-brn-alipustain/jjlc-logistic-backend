package com.ace_brn.JJLCLogisticBackend.truck.repository;

import com.ace_brn.JJLCLogisticBackend.truck.entity.TruckEntity;
import com.ace_brn.JJLCLogisticBackend.truck.entity.TruckType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TruckRepository extends JpaRepository<TruckEntity, Long> {

    Optional<TruckEntity> findByTruckType(TruckType truckType);

    Optional<TruckEntity> findById (Long id);
    boolean existsByPlateNumber (String plateNumber);
}
