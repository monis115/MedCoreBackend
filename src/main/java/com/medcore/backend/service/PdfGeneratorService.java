package com.medcore.backend.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.medcore.backend.entity.Doctor;
import com.medcore.backend.entity.HospitalProfile;
import com.medcore.backend.entity.Patient;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class PdfGeneratorService {

    private static final String BILLS_DIR = System.getProperty("user.home") + File.separator + "medcore_bills";

    public String generateBillPdf(HospitalProfile hospital, Patient patient, Doctor doctor, Double totalAmount) {
        // Ensure bills directory exists
        File dir = new File(BILLS_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // Generate unique filename
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = "Bill_" + patient.getName().replaceAll("\\s+", "_") + "_" + timestamp + ".pdf";
        String filePath = BILLS_DIR + File.separator + fileName;

        try {
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            // ========== HOSPITAL HEADER ==========
            Font hospitalFont = new Font(Font.HELVETICA, 22, Font.BOLD, new Color(0, 102, 153));
            Paragraph hospitalName = new Paragraph(hospital != null ? hospital.getName() : "Hospital", hospitalFont);
            hospitalName.setAlignment(Element.ALIGN_CENTER);
            document.add(hospitalName);

            if (hospital != null) {
                Font addressFont = new Font(Font.HELVETICA, 10, Font.NORMAL, Color.DARK_GRAY);
                Paragraph hospitalAddress = new Paragraph(hospital.getAddress() + "  |  " + hospital.getPhone(),
                        addressFont);
                hospitalAddress.setAlignment(Element.ALIGN_CENTER);
                document.add(hospitalAddress);
            }

            // Divider line
            Paragraph divider = new Paragraph("________________________________________________________");
            divider.setAlignment(Element.ALIGN_CENTER);
            divider.setSpacingAfter(15);
            document.add(divider);

            // ========== BILL TITLE ==========
            Font titleFont = new Font(Font.HELVETICA, 16, Font.BOLD);
            Paragraph title = new Paragraph("INVOICE / BILL", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(10);
            document.add(title);

            // Date
            Font dateFont = new Font(Font.HELVETICA, 10, Font.NORMAL, Color.GRAY);
            Paragraph datePara = new Paragraph(
                    "Date: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a")),
                    dateFont);
            datePara.setAlignment(Element.ALIGN_RIGHT);
            datePara.setSpacingAfter(15);
            document.add(datePara);

            // ========== PATIENT & DOCTOR DETAILS TABLE ==========
            PdfPTable detailsTable = new PdfPTable(2);
            detailsTable.setWidthPercentage(100);
            detailsTable.setSpacingAfter(20);

            Font labelFont = new Font(Font.HELVETICA, 10, Font.BOLD, new Color(0, 102, 153));
            Font valueFont = new Font(Font.HELVETICA, 10, Font.NORMAL);

            // Patient details column
            PdfPCell patientCell = new PdfPCell();
            patientCell.setBorder(Rectangle.NO_BORDER);
            patientCell.addElement(new Paragraph("PATIENT DETAILS", labelFont));
            patientCell.addElement(new Paragraph("Name: " + patient.getName(), valueFont));
            patientCell.addElement(
                    new Paragraph("Age: " + patient.getAge() + " | Gender: " + patient.getGender(), valueFont));
            patientCell.addElement(new Paragraph("Phone: " + patient.getPhone(), valueFont));
            detailsTable.addCell(patientCell);

            // Doctor details column
            PdfPCell doctorCell = new PdfPCell();
            doctorCell.setBorder(Rectangle.NO_BORDER);
            doctorCell.addElement(new Paragraph("DOCTOR DETAILS", labelFont));
            doctorCell.addElement(new Paragraph("Name: " + doctor.getName(), valueFont));
            doctorCell.addElement(new Paragraph("Specialization: " + doctor.getSpecialization(), valueFont));
            doctorCell.addElement(new Paragraph("Consultation Fee: ₹" + doctor.getConsultationFee(), valueFont));
            detailsTable.addCell(doctorCell);

            document.add(detailsTable);

            // ========== BILLING TABLE ==========
            PdfPTable billTable = new PdfPTable(2);
            billTable.setWidthPercentage(100);
            billTable.setWidths(new float[] { 3, 1 });
            billTable.setSpacingAfter(20);

            Font tableHeaderFont = new Font(Font.HELVETICA, 11, Font.BOLD, Color.WHITE);
            Font tableValueFont = new Font(Font.HELVETICA, 11, Font.NORMAL);

            // Header row
            PdfPCell descHeader = new PdfPCell(new Paragraph("Description", tableHeaderFont));
            descHeader.setBackgroundColor(new Color(0, 102, 153));
            descHeader.setPadding(8);
            billTable.addCell(descHeader);

            PdfPCell amountHeader = new PdfPCell(new Paragraph("Amount", tableHeaderFont));
            amountHeader.setBackgroundColor(new Color(0, 102, 153));
            amountHeader.setPadding(8);
            amountHeader.setHorizontalAlignment(Element.ALIGN_RIGHT);
            billTable.addCell(amountHeader);

            // Consultation row
            PdfPCell consultDesc = new PdfPCell(
                    new Paragraph("Consultation - " + doctor.getSpecialization(), tableValueFont));
            consultDesc.setPadding(6);
            billTable.addCell(consultDesc);

            PdfPCell consultAmount = new PdfPCell(new Paragraph("₹" + doctor.getConsultationFee(), tableValueFont));
            consultAmount.setPadding(6);
            consultAmount.setHorizontalAlignment(Element.ALIGN_RIGHT);
            billTable.addCell(consultAmount);

            // Total row
            Font totalFont = new Font(Font.HELVETICA, 13, Font.BOLD, new Color(0, 102, 153));

            PdfPCell totalLabel = new PdfPCell(new Paragraph("TOTAL AMOUNT", totalFont));
            totalLabel.setPadding(10);
            totalLabel.setBackgroundColor(new Color(230, 240, 245));
            billTable.addCell(totalLabel);

            PdfPCell totalValue = new PdfPCell(new Paragraph("₹" + totalAmount, totalFont));
            totalValue.setPadding(10);
            totalValue.setHorizontalAlignment(Element.ALIGN_RIGHT);
            totalValue.setBackgroundColor(new Color(230, 240, 245));
            billTable.addCell(totalValue);

            document.add(billTable);

            // ========== FOOTER ==========
            Paragraph footer = new Paragraph(
                    "Thank you for choosing " + (hospital != null ? hospital.getName() : "our hospital") + "!",
                    new Font(Font.HELVETICA, 10, Font.ITALIC, Color.GRAY));
            footer.setAlignment(Element.ALIGN_CENTER);
            footer.setSpacingBefore(30);
            document.add(footer);

            document.close();
            System.out.println("📄 PDF generated: " + filePath);

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF: " + e.getMessage(), e);
        }

        return filePath;
    }
}
