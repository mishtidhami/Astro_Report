package com.astrolearn.numerology.model;

import lombok.Data;
import java.util.List;

@Data
public class Grid {
    private String type;
    private String input;
    private List<Integer> repeatingNumbers;
    private List<Integer> missingNumbers;
}