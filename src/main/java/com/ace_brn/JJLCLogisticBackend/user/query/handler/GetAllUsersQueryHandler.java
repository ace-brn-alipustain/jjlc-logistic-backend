package com.ace_brn.JJLCLogisticBackend.user.query.handler;


import com.ace_brn.JJLCLogisticBackend.common.PageMapper;
import com.ace_brn.JJLCLogisticBackend.common.PageResponse;
import com.ace_brn.JJLCLogisticBackend.user.Entity.UserMapper;
import com.ace_brn.JJLCLogisticBackend.user.Repository.UserRepository;
import com.ace_brn.JJLCLogisticBackend.user.query.GetAllUsersQuery;
import com.ace_brn.JJLCLogisticBackend.user.query.userDTO.GetAllUsersDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class GetAllUsersQueryHandler {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public GetAllUsersQueryHandler(UserRepository userRepository,
                                   UserMapper userMapper){
        this.userRepository=userRepository;
        this.userMapper=userMapper;
    }

    public PageResponse<GetAllUsersDTO> handle(GetAllUsersQuery query){

        Pageable pageable = PageRequest.of(
                query.page(),
                query.size()
        );

      Page<GetAllUsersDTO> page =
              userRepository.findAll(pageable)
                      .map(userMapper::toResponseListOfUser);

       return PageMapper.from(page);


    }
}
