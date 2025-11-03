package com.example.gangawatermonitor.controller;

import com.example.gangawatermonitor.model.Admin;
import com.example.gangawatermonitor.model.Measurement;
import com.example.gangawatermonitor.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // Signup
    @PostMapping("/signup")
    public Admin signup(@RequestBody Admin admin) {
        return adminService.signup(admin);
    }

    // Login
    @PostMapping("/login")
    public String login(@RequestBody Admin admin) {
        boolean success = adminService.login(admin.getUsername(), admin.getPassword());
        return success ? "Login Successful" : "Invalid Credentials";
    }

    // Update Measurement
    @PutMapping("/measurements/{id}")
    public Measurement updateMeasurement(@PathVariable String id, @RequestBody Measurement measurement) {
        return adminService.updateMeasurement(id, measurement);
    }

    // Delete Measurement
    @DeleteMapping("/measurements/{id}")
    public String deleteMeasurement(@PathVariable String id) {
        adminService.deleteMeasurement(id);
        return "Measurement deleted successfully with id " + id;
    }
}
