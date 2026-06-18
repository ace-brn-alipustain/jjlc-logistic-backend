package com.ace_brn.JJLCLogisticBackend.user.Entity;


import com.ace_brn.JJLCLogisticBackend.user.command.CreateUserCommand;
import com.ace_brn.JJLCLogisticBackend.user.query.userDTO.GetAllUsersDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface UserMapper {



    default UserEntity toEntity(CreateUserCommand command){
        UUID id= UUID.randomUUID();
        UserEntity user = UserEntity.builder()
                .userId(id)
                .email(command.email())
                .firstName(command.firstName())
                .lastName(command.lastName())
                .password(command.password())
                .age(command.age())
                .build();
        return user;
    }
   GetAllUsersDTO toResponseListOfUser(UserEntity user);
}
