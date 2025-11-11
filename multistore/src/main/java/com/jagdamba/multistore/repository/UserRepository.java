package com.jagdamba.multistore.repository;

import com.jagdamba.multistore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // find user by username — used during login and for UserDetailsService
    Optional<User> findByUsername(String username);
}