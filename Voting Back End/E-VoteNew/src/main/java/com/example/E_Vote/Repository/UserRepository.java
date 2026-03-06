package com.example.E_Vote.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.E_Vote.Entity.UserEntity;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    Optional<UserEntity> findByEmail(String email);
}