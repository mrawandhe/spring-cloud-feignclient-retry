package com.example.external;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.dto.PatientScan;

import io.github.resilience4j.retry.annotation.Retry;

@FeignClient(name = "scan-service", url = "${scan.service.url}")
public interface ScanServiceClient {

    @GetMapping("/api/scan/{patientId}")
    @Retry(name = "scanServiceRetry")
    List<PatientScan> getScansByPatientId(@PathVariable("patientId") Long patientId);
    
}