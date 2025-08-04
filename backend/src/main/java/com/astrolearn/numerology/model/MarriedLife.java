package com.astrolearn.numerology.model;

import lombok.Data;
import java.util.List;

@Data
public class MarriedLife {
    private List<Integer> compatiblePartnerNumbers;
    private String idealPartnerType;
    private String marriageOutlook;
    private List<String> tips;
}