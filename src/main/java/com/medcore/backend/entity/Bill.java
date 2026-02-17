package com.medcore.backend.entity;

import jakarta.persistence.CascadeType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.time.LocalDateTime;

@Entity
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;
    private Long doctorId;
    private Double totalAmount;
    private String pdfPath;
    private LocalDateTime createdDate = LocalDateTime.now();

    @OneToMany(mappedBy = "bill", cascade = CascadeType.ALL, orphanRemoval = true)
    @com.fasterxml.jackson.annotation.JsonManagedReference
    private java.util.List<BillItem> billItems = new java.util.ArrayList<>();

    public Bill() {
    }

    public Bill(Long id, Long patientId, Long doctorId, Double totalAmount, String pdfPath) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.totalAmount = totalAmount;
        this.pdfPath = pdfPath;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getPdfPath() {
        return pdfPath;
    }

    public void setPdfPath(String pdfPath) {
        this.pdfPath = pdfPath;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public java.util.List<BillItem> getBillItems() {
        return billItems;
    }

    public void setBillItems(java.util.List<BillItem> billItems) {
        this.billItems = billItems;
        if (billItems != null) {
            for (BillItem item : billItems) {
                item.setBill(this);
            }
        }
    }

    public void addBillItem(BillItem item) {
        billItems.add(item);
        item.setBill(this);
    }
}
