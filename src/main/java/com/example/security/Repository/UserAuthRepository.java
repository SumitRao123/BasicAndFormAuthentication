package com.example.security.Repository;

import com.example.security.Entity.UserAuthEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserAuthRepository  extends JpaRepository<UserAuthEntity,Long> {

    Optional<UserAuthEntity> findByusername(String username);
}
