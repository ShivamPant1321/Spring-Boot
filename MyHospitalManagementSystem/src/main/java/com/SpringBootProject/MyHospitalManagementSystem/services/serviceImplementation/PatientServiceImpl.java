package com.SpringBootProject.MyHospitalManagementSystem.services.serviceImplementation;

import com.SpringBootProject.MyHospitalManagementSystem.dto.CreatePatientDto;
import com.SpringBootProject.MyHospitalManagementSystem.dto.PatientDto;
import com.SpringBootProject.MyHospitalManagementSystem.entity.Patient;
import com.SpringBootProject.MyHospitalManagementSystem.repository.PatientRepository;
import com.SpringBootProject.MyHospitalManagementSystem.services.PatientService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    private final ModelMapper modelMapper;

    @Override
    public List<PatientDto> getAllPatient() {
        List<Patient> patientList = patientRepository.findAll();
        List<PatientDto>  patientDtoList = new ArrayList<>();
        for (Patient patient : patientList) {
            PatientDto patientDto = modelMapper.map(patient, PatientDto.class);
            patientDtoList.add(patientDto);
        }
        return patientDtoList;
    }

    @Override
    public PatientDto getPatientById(Long id) {
        Patient patient = patientRepository.findById(id).orElseThrow();
        return modelMapper.map(patient, PatientDto.class);
    }

    @Override
    public void deletePatientById(Long id) {
        Patient patient = patientRepository.findById(id).orElseThrow();
        PatientDto patientDto = modelMapper.map(patient, PatientDto.class);
        patientRepository.delete(patient);
    }

    @Override
    @Transactional
    public PatientDto createPatient(CreatePatientDto createPatientDto) {
        Patient patient = new Patient();
        modelMapper.map(createPatientDto, patient);
        patientRepository.save(patient);
        return modelMapper.map(patient, PatientDto.class);
    }
}
