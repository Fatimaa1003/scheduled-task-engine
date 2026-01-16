package com.scheduler.example.repo;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.scheduler.example.entity.User;

public interface UserRepository extends JpaRepository<User, UUID> {

}
