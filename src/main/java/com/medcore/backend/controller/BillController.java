package com.medcore.backend.controller;

import com.medcore.backend.entity.Bill;
import com.medcore.backend.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    @Autowired
    private BillService service;

    @PostMapping("/generate")
    public Bill generateBill(@RequestBody Bill bill) {
        return service.generateBill(bill);
    }

    @GetMapping
    public List<Bill> getAllBills() {
        return service.getAllBills();
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable Long id) {
        return service.getBillById(id);
    }

    @GetMapping("/patient/{patientId}")
    public List<Bill> getBillsByPatientId(@PathVariable Long patientId) {
        return service.getBillsByPatientId(patientId);
    }

    @GetMapping("/doctor/{doctorId}")
    public List<Bill> getBillsByDoctorId(@PathVariable Long doctorId) {
        return service.getBillsByDoctorId(doctorId);
    }
}
