package com.astrolearn.numerology.model;

import lombok.Data;

@Data
public class MonthPrediction {
    private int month;
    private int pyr; // Personal Year
    private int pmo; // Personal Month
    private int mda; // Major Dasha
    private int ada; // Antardasha
    private int summation;
    private String interpretation;
}