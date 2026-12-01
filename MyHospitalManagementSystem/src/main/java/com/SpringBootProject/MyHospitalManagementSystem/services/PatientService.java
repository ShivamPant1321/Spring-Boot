package com.SpringBootProject.MyHospitalManagementSystem.services;

import com.SpringBootProject.MyHospitalManagementSystem.dto.CreatePatientDto;
import com.SpringBootProject.MyHospitalManagementSystem.dto.PatientDto;

import java.util.List;


public interface PatientService {

    List<PatientDto> getAllPatient();

    PatientDto getPatientById(Long id);

    void deletePatientById(Long id);

    PatientDto createPatient(CreatePatientDto createPatientDto);
}
