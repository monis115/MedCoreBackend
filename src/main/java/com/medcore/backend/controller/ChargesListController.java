package com.medcore.backend.controller;

import com.medcore.backend.entity.ChargesList;
import com.medcore.backend.service.ChargesListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/charges")
@CrossOrigin(origins = "http://localhost:4200")
public class ChargesListController {

    @Autowired
    private ChargesListService service;

    @PostMapping("/add")
    public ChargesList addChargesList(@RequestBody ChargesList chargesList) {
        return service.addChargesList(chargesList);
    }

    @GetMapping
    public List<ChargesList> getAllChargesLists() {
        return service.getAllChargesLists();
    }

    @GetMapping("/{id}")
    public ChargesList getChargesListById(@PathVariable Long id) {
        return service.getChargesListById(id);
    }

    @PutMapping("/update/{id}")
    public ChargesList updateChargesList(@PathVariable Long id, @RequestBody ChargesList chargesList) {
        return service.updateChargesList(id, chargesList);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteChargesList(@PathVariable Long id) {
        service.deleteChargesList(id);
    }
}
