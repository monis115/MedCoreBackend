package com.medcore.backend.service;

import com.medcore.backend.entity.Bill;
import com.medcore.backend.entity.Doctor;
import com.medcore.backend.entity.HospitalProfile;
import com.medcore.backend.entity.Patient;
import com.medcore.backend.repository.BillRepository;
import com.medcore.backend.repository.DoctorRepository;
import com.medcore.backend.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private HospitalProfileService hospitalProfileService;

    @Autowired
    private PdfGeneratorService pdfGeneratorService;

    public Bill generateBill(Bill bill) {
        // Validate patient exists
        Patient patient = patientRepository.findById(bill.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + bill.getPatientId()));

        // Validate doctor exists
        Doctor doctor = doctorRepository.findById(bill.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + bill.getDoctorId()));

        // Get hospital profile for PDF header
        HospitalProfile hospital = hospitalProfileService.getProfile();

        // Generate PDF
        String pdfPath = pdfGeneratorService.generateBillPdf(hospital, patient, doctor, bill.getTotalAmount());
        bill.setPdfPath(pdfPath);

        // Save and return bill
        return billRepository.save(bill);
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill getBillById(Long id) {
        return billRepository.findById(id).orElse(null);
    }

    public List<Bill> getBillsByPatientId(Long patientId) {
        return billRepository.findByPatientId(patientId);
    }

    public List<Bill> getBillsByDoctorId(Long doctorId) {
        return billRepository.findByDoctorId(doctorId);
    }
}
