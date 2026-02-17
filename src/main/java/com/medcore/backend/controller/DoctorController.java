package com.medcore.backend.controller;

import com.medcore.backend.entity.Doctor;
import com.medcore.backend.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorService service;

    @PostMapping("/add")
    public Doctor addDoctor(@RequestBody Doctor doctor) {
        return service.addDoctor(doctor);
    }

    @GetMapping
    public List<Doctor> getAllDoctors(@RequestParam(required = false, defaultValue = "true") boolean activeOnly) {
        if (activeOnly) {
            return service.getAllActiveDoctors();
        }
        return service.getAllDoctors();
    }

    @PutMapping("/update/{id}")
    public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        return service.updateDoctor(id, doctor);
    }

    // Soft delete
    @DeleteMapping("/delete/{id}")
    public void deleteDoctor(@PathVariable Long id) {
        service.softDeleteDoctor(id);
    }
}
