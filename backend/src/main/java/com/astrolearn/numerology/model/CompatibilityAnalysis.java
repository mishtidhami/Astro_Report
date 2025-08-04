package com.astrolearn.numerology.model;

import lombok.Data;
import java.util.List;

@Data
public class CompatibilityAnalysis {
    private String nameCompatibility;
    private String nameCompatibilityWithBhagyank;
    private String mobileCompatibilityWithMulank;
    private String mobileCompatibilityWithBhagyank;
    private List<String> nameSuggestions;
    private List<String> mobileSuggestions;
}