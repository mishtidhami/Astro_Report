package com.astrolearn.numerology.model;

import lombok.Data;
import java.util.List;

@Data
public class PositionAnalysis {
    private List<PositionEffect> effects;
}