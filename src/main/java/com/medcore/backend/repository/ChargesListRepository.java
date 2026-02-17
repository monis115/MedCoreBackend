package com.medcore.backend.repository;

import com.medcore.backend.entity.ChargesList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChargesListRepository extends JpaRepository<ChargesList, Long> {
}
