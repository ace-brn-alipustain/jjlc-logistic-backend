package com.ace_brn.JJLCLogisticBackend.user.controller.userQueryController;


import com.ace_brn.JJLCLogisticBackend.common.ApiResponse;
import com.ace_brn.JJLCLogisticBackend.common.PageResponse;
import com.ace_brn.JJLCLogisticBackend.user.query.GetAllUsersQuery;
import com.ace_brn.JJLCLogisticBackend.user.query.handler.GetAllUsersQueryHandler;
import com.ace_brn.JJLCLogisticBackend.user.query.userDTO.GetAllUsersDTO;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/user/query")
public class UserQueryController {

    private final GetAllUsersQueryHandler handler;

    public UserQueryController(GetAllUsersQueryHandler handler){
        this.handler=handler;
    }


    // retrieve all users with pagination
    @GetMapping("/userList")
    public ResponseEntity<ApiResponse<PageResponse<GetAllUsersDTO>>> getUsers(
            @RequestParam (defaultValue = "0")int page,
            @RequestParam (defaultValue = "10") int size


    ) {
        var result = handler.handle(
                new GetAllUsersQuery(page,size)
        );

        return ResponseEntity.ok(
                ApiResponse.success(result)
        );


    }
}
