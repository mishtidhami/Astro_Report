package com.astrolearn.numerology.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ClientRequest {
    
    @NotBlank(message = "Full name is required")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Name should contain only letters and spaces")
    private String fullName;
    
    @NotBlank(message = "Date of birth is required")
    @Pattern(regexp = "^(0[1-9]|[12][0-9]|3[01])-(0[1-9]|1[012])-(19|20)\\d\\d$", 
             message = "Date of birth must be in DD-MM-YYYY format")
    private String dateOfBirth;
    
    @Pattern(regexp = "^([01]?[0-9]|2[0-3]):[0-5][0-9]$", 
             message = "Time of birth must be in HH:MM format (24-hour)")
    private String timeOfBirth;
    
    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile number must be 10 digits starting with 6-9")
    private String mobileNumber;
    
    @NotBlank(message = "Gender is required")
    @Pattern(regexp = "^(Male|Female|Other)$", message = "Gender must be Male, Female, or Other")
    private String gender;
}