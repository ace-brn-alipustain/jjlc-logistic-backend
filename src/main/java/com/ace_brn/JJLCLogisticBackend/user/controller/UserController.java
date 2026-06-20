package com.ace_brn.JJLCLogisticBackend.user.controller;


import com.ace_brn.JJLCLogisticBackend.common.ApiResponse;
import com.ace_brn.JJLCLogisticBackend.user.command.CreateUserCommand;
import com.ace_brn.JJLCLogisticBackend.user.command.handler.CreateUserCommandHandler;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/user")
public class UserController {


    private final CreateUserCommandHandler handler;
    public UserController(CreateUserCommandHandler handler){
        this.handler=handler;
    }
    @PostMapping("/create-user")
    public ResponseEntity<ApiResponse<Void>> createUser(@Valid @RequestBody CreateUserCommand command,

                                        HttpServletRequest request){
        handler.handle(command);
        ApiResponse<Void> response = new ApiResponse(
                LocalDateTime.now(),
                HttpStatus.CREATED.value(),
                "User successfully created",
               null
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
