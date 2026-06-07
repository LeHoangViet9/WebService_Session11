package com.rikkei.session11.service.mapper;

import com.rikkei.session11.model.dto.request.PatientRequest;
import com.rikkei.session11.model.dto.response.PatientResponse;
import com.rikkei.session11.model.entity.Patient;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PatientMapper {
    Patient toEntity(PatientRequest dto);

    PatientResponse toResponse(Patient patient);
}
