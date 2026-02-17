package com.medcore.backend.service;

import com.medcore.backend.entity.Patient;
import com.medcore.backend.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repository;

    public Patient addPatient(Patient patient) {
        return repository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    public Patient getPatientById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Patient updatePatient(Long id, Patient patientData) {
        Optional<Patient> existingPatient = repository.findById(id);
        if (existingPatient.isPresent()) {
            Patient patient = existingPatient.get();
            patient.setName(patientData.getName());
            patient.setAge(patientData.getAge());
            patient.setGender(patientData.getGender());
            patient.setAddress(patientData.getAddress());
            patient.setPhone(patientData.getPhone());
            return repository.save(patient);
        }
        return null;
    }

    public void deletePatient(Long id) {
        repository.deleteById(id);
    }
}
