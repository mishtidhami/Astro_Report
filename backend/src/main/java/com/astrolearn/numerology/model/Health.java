package com.astrolearn.numerology.model;

import lombok.Data;
import java.util.List;

@Data
public class Health {
    private String healthTendency;
    private List<String> suggestions;
}