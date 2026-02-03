package com.example.minor_project1.repositories;

import com.example.minor_project1.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRepository extends JpaRepository<User,Integer> {
    User findByUsername(String username);
}
