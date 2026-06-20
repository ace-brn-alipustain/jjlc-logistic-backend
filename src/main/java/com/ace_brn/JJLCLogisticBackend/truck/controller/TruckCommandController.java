package com.ace_brn.JJLCLogisticBackend.truck.controller;


import com.ace_brn.JJLCLogisticBackend.common.ApiResponse;
import com.ace_brn.JJLCLogisticBackend.truck.command.handler.CreateTruckCommandHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TruckCommandController {

    private final CreateTruckCommandHandler handler;

    public TruckCommandController(CreateTruckCommandHandler handler){
        this.handler=handler;
    }

    public ResponseEntity<ApiResponse<Void>> create(@RequestBody )
}
