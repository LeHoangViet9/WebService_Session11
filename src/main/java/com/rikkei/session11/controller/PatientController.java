package com.rikkei.session11.controller;

import com.rikkei.session11.model.dto.request.PatientRequest;
import com.rikkei.session11.model.dto.response.ApiResponse;
import com.rikkei.session11.model.dto.response.PatientResponse;
import com.rikkei.session11.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/patients")
@Slf4j
public class PatientController {
    private final PatientService patientService;
    @PostMapping
    public ResponseEntity<ApiResponse<PatientResponse>> createPatient(@Valid @RequestBody PatientRequest patient) {
        log.info("Thêm bệnh nhân : {}", patient.getFullName());
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Thêm bệnh nhân thành công",
                patientService.createPatient(patient),
                HttpStatus.CREATED
        ),HttpStatus.CREATED);
    }
}
