package com.ace_brn.JJLCLogisticBackend.user.Controller;


import com.ace_brn.JJLCLogisticBackend.user.command.CreateUserCommand;
import com.ace_brn.JJLCLogisticBackend.user.command.Handler.CreateUserCommandHandler;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {


    private final CreateUserCommandHandler handler;
    public UserController(CreateUserCommandHandler handler){
        this.handler=handler;
    }
    @PostMapping("/create-user")
    public ResponseEntity<?> createUser(@Valid @RequestBody CreateUserCommand command){
        handler.handle(command);
       return ResponseEntity.status(HttpStatus.CREATED).body("User Created");
    }
}
