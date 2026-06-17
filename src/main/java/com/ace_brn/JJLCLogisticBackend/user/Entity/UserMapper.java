package com.ace_brn.JJLCLogisticBackend.user.Entity;


import com.ace_brn.JJLCLogisticBackend.user.command.CreateUserCommand;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {



    default UserEntity toEntity(CreateUserCommand command){
        UserEntity user = UserEntity.builder()
                .email(command.email())
                .firstName(command.firstName())
                .lastName(command.lastName())
                .build();
        return user;
    }
}
