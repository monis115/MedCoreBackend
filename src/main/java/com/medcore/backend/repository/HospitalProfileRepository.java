package com.medcore.backend.repository;

import com.medcore.backend.entity.HospitalProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalProfileRepository extends JpaRepository<HospitalProfile, Long> {
}
