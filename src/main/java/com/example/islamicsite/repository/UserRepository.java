package com.example.islamicsite.repository;

import com.example.islamicsite.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
