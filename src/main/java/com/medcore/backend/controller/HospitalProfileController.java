package com.medcore.backend.controller;

import com.medcore.backend.entity.HospitalProfile;
import com.medcore.backend.service.HospitalProfileService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hospital")
public class HospitalProfileController {

    @Autowired
    private HospitalProfileService service;

    @PostMapping("/add")
    public HospitalProfile createProfile(@Valid @RequestBody HospitalProfile profile) {
        return service.createProfile(profile);
    }

    @GetMapping("/info")
    public HospitalProfile getProfile() {
        return service.getProfile();
    }

    @PutMapping("/update")
    public HospitalProfile updateProfile(@Valid @RequestBody HospitalProfile profile) {
        return service.updateProfile(profile);
    }

    @DeleteMapping("/delete")
    public void deleteProfile() {
        service.deleteProfile();
    }
}
