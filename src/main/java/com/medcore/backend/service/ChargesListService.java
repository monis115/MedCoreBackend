package com.medcore.backend.service;

import com.medcore.backend.entity.ChargesList;
import com.medcore.backend.repository.ChargesListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChargesListService {

    @Autowired
    private ChargesListRepository repository;

    public ChargesList addChargesList(ChargesList chargesList) {
        return repository.save(chargesList);
    }

    public List<ChargesList> getAllChargesLists() {
        return repository.findAll();
    }

    public ChargesList getChargesListById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public ChargesList updateChargesList(Long id, ChargesList chargesList) {
        return repository.findById(id).map(existing -> {
            existing.setItemName(chargesList.getItemName());
            existing.setValue(chargesList.getValue());
            return repository.save(existing);
        }).orElse(null);
    }

    public void deleteChargesList(Long id) {
        repository.deleteById(id);
    }
}
