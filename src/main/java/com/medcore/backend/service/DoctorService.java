package com.medcore.backend.service;

import com.medcore.backend.entity.Doctor;
import com.medcore.backend.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository repository;

    public Doctor addDoctor(Doctor doctor) {
        // Ensure default active status
        doctor.setIsActive(true);
        return repository.save(doctor);
    }

    public List<Doctor> getAllActiveDoctors() {
        return repository.findByIsActiveTrue();
    }

    public List<Doctor> getAllDoctors() {
        return repository.findAll();
    }

    public Doctor updateDoctor(Long id, Doctor doctorData) {
        Optional<Doctor> existingDoctor = repository.findById(id);
        if (existingDoctor.isPresent()) {
            Doctor doctor = existingDoctor.get();
            doctor.setName(doctorData.getName());
            doctor.setSpecialization(doctorData.getSpecialization());
            doctor.setConsultationFee(doctorData.getConsultationFee());
            return repository.save(doctor);
        }
        return null; // Or throw exception
    }

    public void softDeleteDoctor(Long id) {
        Optional<Doctor> doctor = repository.findById(id);
        if (doctor.isPresent()) {
            Doctor d = doctor.get();
            d.setIsActive(false);
            repository.save(d);
        }
    }
}
