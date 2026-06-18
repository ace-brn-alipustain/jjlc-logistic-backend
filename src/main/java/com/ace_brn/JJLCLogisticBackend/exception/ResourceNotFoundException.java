package com.ace_brn.JJLCLogisticBackend.exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String message){
        super (message);
    }
}
