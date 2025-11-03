package com.example.gangawatermonitor.service;

import com.example.gangawatermonitor.model.Admin;
import com.example.gangawatermonitor.model.Measurement;
import com.example.gangawatermonitor.repository.AdminRepository;
import com.example.gangawatermonitor.repository.MeasurementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private MeasurementRepository measurementRepository;

    // Admin Signup
    public Admin signup(Admin admin) {
        return adminRepository.save(admin);
    }

    // Admin Login (basic check)
    public boolean login(String username, String password) {
        Optional<Admin> admin = adminRepository.findByUsername(username);
        return admin.isPresent() && admin.get().getPassword().equals(password);
    }

    // Update Measurement
    public Measurement updateMeasurement(String id, Measurement newData) {
        return measurementRepository.findById(id).map(m -> {
            m.setSiteId(newData.getSiteId());
            m.setTimestamp(newData.getTimestamp());
            m.setDO(newData.getDO());
            m.setBOD(newData.getBOD());
            m.setNitrate(newData.getNitrate());
            m.setFecalColiform(newData.getFecalColiform());
            return measurementRepository.save(m);
        }).orElseThrow(() -> new RuntimeException("Measurement not found with id " + id));
    }

    // Delete Measurement
    public void deleteMeasurement(String id) {
        measurementRepository.deleteById(id);
    }
}
