package com.SpringBootProject.MyHospitalManagementSystem.dto;

import com.SpringBootProject.MyHospitalManagementSystem.entity.type.BloodGroupType;
import com.SpringBootProject.MyHospitalManagementSystem.entity.type.Gender;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePatientDto {

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    private String lastName;

    @NotNull(message = "Birth date is required")
    @Past(message = "Birth date must be in the past")
    private LocalDate birthDate;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotNull(message = "Blood group is required")
    private BloodGroupType bloodGroupType;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^(?:\\+91[- ]?)?[6-9]\\d{9}$",
            message = "Enter a valid mobile number"
    )
    private String phoneNumber;

    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 250, message = "Address must be between 5 and 250 characters")
    private String address;
}