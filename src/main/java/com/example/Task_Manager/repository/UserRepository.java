package com.example.Task_Manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Task_Manager.model.user;

public interface UserRepository extends JpaRepository<user, Long> {

    user findByUsername(String username);  

}
