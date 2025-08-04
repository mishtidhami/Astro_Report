package com.astrolearn.numerology.model;

import lombok.Data;
import java.util.List;

@Data
public class YearPrediction {
    private int year;
    private int luckyNumber;
    private String luckyNumberEffect;
    private List<MonthPrediction> monthPredictions;
}