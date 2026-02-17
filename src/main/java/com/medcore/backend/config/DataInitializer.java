package com.medcore.backend.config;

import com.medcore.backend.entity.HospitalProfile;
import com.medcore.backend.repository.HospitalProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private HospitalProfileRepository hospitalProfileRepository;

    @Override
    public void run(String... args) {
        if (hospitalProfileRepository.count() == 0) {
            HospitalProfile defaultProfile = new HospitalProfile();
            defaultProfile.setName("Please Configure Hospital");
            defaultProfile.setAddress("Address");
            defaultProfile.setPhone("Phone");
            hospitalProfileRepository.save(defaultProfile);
            System.out.println("✅ Default Hospital Profile created. Please update via API.");
        }
    }
}
