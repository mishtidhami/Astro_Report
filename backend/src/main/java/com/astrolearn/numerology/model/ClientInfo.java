package com.astrolearn.numerology.model;

import lombok.Data;

@Data
public class ClientInfo {
    private String fullName;
    private String dateOfBirth;
    private String timeOfBirth;
    private String mobileNumber;
    private String gender;
    private String reportDate;
}