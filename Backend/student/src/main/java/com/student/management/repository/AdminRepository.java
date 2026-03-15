package com.student.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.management.model.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer> {

    Admin findByUsernameAndPassword(String username, String password);
    
}
