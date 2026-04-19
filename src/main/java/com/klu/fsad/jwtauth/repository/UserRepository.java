package com.klu.fsad.jwtauth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.fsad.jwtauth.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}