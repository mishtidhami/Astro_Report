package com.astrolearn.numerology.model;

import lombok.Data;
import java.util.List;

@Data
public class Music {
    private List<String> recommended;
    private List<String> healingFrequencies;
    private List<String> avoid;
}