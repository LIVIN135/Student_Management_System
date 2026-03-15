package com.student.management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.student.management.model.Admin;
import com.student.management.service.AdminService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public Admin addAdmin(@RequestBody Admin admin) {
        Admin admin1=service.login(admin.getUsername(), admin.getPassword());
        if(admin1!=null){
            return admin1;
        }
        return service.addAdmin(admin);
    }

    @PostMapping("/authenticate")
    public Admin login(@RequestBody Admin admin) {
        return service.login(admin.getUsername(), admin.getPassword());
    }
    
    @GetMapping("/all")
    public List<Admin> getAllAdmins() {
        return service.getAllAdmins();
    }
}
