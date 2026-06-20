package com.ace_brn.JJLCLogisticBackend.truck.entity;

public enum TruckType {
    SIX_WHEELS("6Wheels"),
    TEN_WHEELS("10Wheels");

    private final String value;

    TruckType(String value){
        this.value=value;
    }

    public String getValue(){
        return value;
    }
}
