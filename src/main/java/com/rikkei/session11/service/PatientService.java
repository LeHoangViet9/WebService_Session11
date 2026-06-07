package com.rikkei.session11.service;

import com.rikkei.session11.model.dto.request.PatientRequest;
import com.rikkei.session11.model.dto.response.PatientResponse;
import com.rikkei.session11.model.entity.Patient;

public interface PatientService {
    PatientResponse createPatient(PatientRequest patient);
}
