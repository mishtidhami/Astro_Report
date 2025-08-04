package com.astrolearn.numerology.controller;

import com.astrolearn.numerology.dto.ClientRequest;
import com.astrolearn.numerology.model.NumerologyReport;
import com.astrolearn.numerology.service.NumerologyCalculationService;
import com.astrolearn.numerology.service.PDFGenerationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/numerology")
@CrossOrigin(origins = "http://localhost:3000")
public class NumerologyController {

    @Autowired
    private NumerologyCalculationService calculationService;

    @Autowired
    private PDFGenerationService pdfService;

    @PostMapping("/generate-report")
    public ResponseEntity<NumerologyReport> generateReport(@Valid @RequestBody ClientRequest request) {
        try {
            NumerologyReport report = calculationService.generateReport(request);
            return ResponseEntity.ok(report);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/generate-pdf")
    public ResponseEntity<byte[]> generatePDF(@Valid @RequestBody ClientRequest request) {
        try {
            NumerologyReport report = calculationService.generateReport(request);
            byte[] pdfBytes = pdfService.generatePDF(report);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "numerology-report.pdf");
            
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdfBytes);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Numerology Report Generator is running!");
    }
}