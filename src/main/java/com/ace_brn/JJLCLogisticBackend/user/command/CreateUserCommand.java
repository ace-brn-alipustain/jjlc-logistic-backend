package com.ace_brn.JJLCLogisticBackend.user.command;

import jakarta.validation.constraints.NotBlank;

public record CreateUserCommand(

        @NotBlank(message = "Email is required.")
        String email,

        @NotBlank(message = "Firstname is required.")
        String firstName,

        @NotBlank(message = "Lastname is required.")
        String lastName,
        String password,
        int age

) {
}
