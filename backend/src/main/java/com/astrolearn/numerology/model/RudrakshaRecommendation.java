package com.astrolearn.numerology.model;

import lombok.Data;
import java.util.List;

@Data
public class RudrakshaRecommendation {
    private String recommendedRudraksha;
    private List<String> benefits;
    private String wearingInstructions;
}