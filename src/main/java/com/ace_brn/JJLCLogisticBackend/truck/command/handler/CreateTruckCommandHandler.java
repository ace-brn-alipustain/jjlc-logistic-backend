package com.ace_brn.JJLCLogisticBackend.truck.command.handler;

import com.ace_brn.JJLCLogisticBackend.exception.ResourceDuplicateException;
import com.ace_brn.JJLCLogisticBackend.truck.command.CreateTruckCommand;
import com.ace_brn.JJLCLogisticBackend.truck.entity.TruckEntity;
import com.ace_brn.JJLCLogisticBackend.truck.entity.TruckMapper;
import com.ace_brn.JJLCLogisticBackend.truck.repository.TruckRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateTruckCommandHandler {

    private final TruckRepository truckRepository;
    private final TruckMapper truckMapper;

    public CreateTruckCommandHandler(
            TruckRepository truckRepository,
            TruckMapper truckMapper){
        this.truckRepository=truckRepository;
        this.truckMapper=truckMapper;
    }

    @Transactional
    public void handle(CreateTruckCommand command){

        if(truckRepository.existsByPlateNumber(command.plateNumber())){
            throw new ResourceDuplicateException("Truck is already exists");
        }
c
        TruckEntity truck = truckMapper.toEntity(command);
        truckRepository.save(truck);



    }

}
