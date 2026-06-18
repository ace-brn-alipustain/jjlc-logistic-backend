package com.ace_brn.JJLCLogisticBackend.user.command.Handler;

import com.ace_brn.JJLCLogisticBackend.exception.ResourceDuplicateException;
import com.ace_brn.JJLCLogisticBackend.exception.ResourceNotFoundException;
import com.ace_brn.JJLCLogisticBackend.user.Entity.UserEntity;
import com.ace_brn.JJLCLogisticBackend.user.Entity.UserMapper;
import com.ace_brn.JJLCLogisticBackend.user.Repository.UserRepository;
import com.ace_brn.JJLCLogisticBackend.user.command.CreateUserCommand;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class CreateUserCommandHandler {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final RedisTemplate<String, Object> redisTemplate;

   public CreateUserCommandHandler(UserRepository userRepository,
                                   RedisTemplate<String,Object> redisTemplate,
                                    UserMapper userMapper){
       this.userRepository=userRepository;
       this.redisTemplate=redisTemplate;
      this.userMapper=userMapper;
  }

    @Transactional
    public void handle(CreateUserCommand command){


        if(userRepository.existsByEmail(command.email())){
            throw new ResourceDuplicateException("Email already have an account! ");
        }

        UserEntity user = userMapper.toEntity(command);
        System.out.println("EMAIL"+ user.getEmail());
        userRepository.save(user);

        try{
            String key = "user"+user.getId();

            redisTemplate.opsForValue().set(key,user);
            Object value = redisTemplate.opsForValue().get(key);

            System.out.println("REDIS VALUE = " + value);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
