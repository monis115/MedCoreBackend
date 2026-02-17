package com.medcore.backend.service;

import com.medcore.backend.entity.HospitalProfile;
import com.medcore.backend.repository.HospitalProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalProfileService {

    @Autowired
    private HospitalProfileRepository repository;

    // Get the single hospital profile
    public HospitalProfile getProfile() {
        List<HospitalProfile> profiles = repository.findAll();
        if (profiles.isEmpty()) {
            return null;
        }
        return profiles.get(0);
    }

    // Create or overwrite the single hospital profile (upsert)
    public HospitalProfile createProfile(HospitalProfile profile) {
        HospitalProfile existing = getProfile();
        if (existing != null) {
            // Update the existing profile instead of throwing an error
            existing.setName(profile.getName());
            existing.setAddress(profile.getAddress());
            existing.setPhone(profile.getPhone());
            return repository.save(existing);
        }
        return repository.save(profile);
    }

    // Update the single hospital profile
    public HospitalProfile updateProfile(HospitalProfile newProfile) {
        HospitalProfile existingProfile = getProfile();
        if (existingProfile != null) {
            existingProfile.setName(newProfile.getName());
            existingProfile.setAddress(newProfile.getAddress());
            existingProfile.setPhone(newProfile.getPhone());
            return repository.save(existingProfile);
        }
        throw new RuntimeException("No Hospital Profile found to update!");
    }

    // Delete the single hospital profile
    public void deleteProfile() {
        repository.deleteAll();
    }
}
