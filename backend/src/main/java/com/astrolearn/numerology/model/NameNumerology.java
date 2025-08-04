package com.astrolearn.numerology.model;

import lombok.Data;
import java.util.List;

@Data
public class NameNumerology {
    private int fullNameCompound;
    private int fullNameReduced;
    private int firstNameCompound;
    private int firstNameReduced;
    private List<Integer> luckyNumbers;
    private List<Integer> unluckyNumbers;
    private List<Integer> neutralNumbers;
}