package com.ace_brn.JJLCLogisticBackend.user.Repository;

import com.ace_brn.JJLCLogisticBackend.user.Entity.UserEntity;
import com.ace_brn.JJLCLogisticBackend.user.query.GetAllUsersQuery;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

   String findByEmail (String email);
   boolean existsByEmail (String email);

}
