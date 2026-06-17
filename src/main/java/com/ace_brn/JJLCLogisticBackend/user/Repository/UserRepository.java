package com.ace_brn.JJLCLogisticBackend.user.Repository;

import com.ace_brn.JJLCLogisticBackend.user.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

   String findByEmail (String email);
   boolean existsByEmail (String email);
}
