package com.student.management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.student.management.model.Admin;
import com.student.management.repository.AdminRepository;

@Service
public class AdminService {

    private final AdminRepository repo;

    public AdminService(AdminRepository repo) {
        this.repo = repo;
    }

    public Admin addAdmin(Admin admin) {
        return repo.save(admin);
    }

    public Admin login(String username, String password) {
        return repo.findByUsernameAndPassword(username, password);
    }

    public List<Admin> getAllAdmins() {
        return repo.findAll();
    }
}
