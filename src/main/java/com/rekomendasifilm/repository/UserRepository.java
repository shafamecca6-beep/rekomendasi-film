package com.rekomendasifilm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rekomendasifilm.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByUsernameAndPassword(String username, String password);

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
}