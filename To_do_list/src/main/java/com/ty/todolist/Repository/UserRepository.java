package com.ty.todolist.Repository;

import com.ty.todolist.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Custom method to find a user by username (required by Spring Security)
    Optional<User> findByUsername(String username);
}