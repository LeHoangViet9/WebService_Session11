package com.rikkei.session11.service.impl;

import com.rikkei.session11.model.dto.request.PatientRequest;
import com.rikkei.session11.model.dto.response.PatientResponse;
import com.rikkei.session11.model.entity.Patient;
import com.rikkei.session11.repository.PatientRepository;
import com.rikkei.session11.service.PatientService;
import com.rikkei.session11.service.mapper.PatientMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    @Override
    public PatientResponse createPatient(PatientRequest patientres) {
        if(patientres.getAge()<0||patientres.getAge()>120){
            log.error("Số tuổi không hợp lệ: {}"+patientres.getAge());
        }
        Patient patient=Patient.builder().fullName(patientres.getFullName()).age(patientres.getAge()).build();

        return patientMapper.toResponse(patientRepository.save(patient));
    }
}
