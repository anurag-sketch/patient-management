package com.example.auth_service.repository;

import com.example.auth_service.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<user, UUID> {

    Optional<user> findByEmail(String email) ;
}
