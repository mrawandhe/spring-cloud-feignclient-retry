package com.example.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.PatientScan;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/scan")
public class PatientController {
	
	List<PatientScan> scans = List.of(
			new PatientScan("MRI", "Brain", LocalDateTime.of(2025, 9, 5, 10, 15), "Normal brain activity observed"),
			new PatientScan("CT", "Chest", LocalDateTime.of(2025, 8, 20, 9, 45), "No signs of infection"),
			new PatientScan("Ultrasound", "Abdomen", LocalDateTime.of(2025, 9, 18, 16, 30),
					"Mild fatty liver detected"),
			new PatientScan("X-Ray", "Knee", LocalDateTime.of(2025, 8, 20, 15, 10), "Minor joint inflammation"),
			new PatientScan("MRI", "Spine", LocalDateTime.of(2025, 7, 14, 12, 0), "Disc bulge at L4-L5 level"),
			new PatientScan("Mammogram", "Breast", LocalDateTime.of(2025, 9, 25, 13, 0), "No abnormalities found"),
			new PatientScan("CT", "Abdomen", LocalDateTime.of(2025, 6, 28, 11, 30), "Gallstones identified"),
			new PatientScan("Ultrasound", "Liver", LocalDateTime.of(2025, 6, 15, 10, 0), "Mild hepatomegaly observed"));	
    
    @GetMapping("/{id}")
    public ResponseEntity<List<PatientScan>> getPetienRecords(@PathVariable Long id) {
    	log.info("Start of scan service");
//    	return scans;
    	throw new RuntimeException("Throwing RuntimeException");
    }
    
}