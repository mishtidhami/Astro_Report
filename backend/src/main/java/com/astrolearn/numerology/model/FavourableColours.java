package com.astrolearn.numerology.model;

import lombok.Data;
import java.util.List;

@Data
public class FavourableColours {
    private List<String> primaryColors;
    private List<String> secondaryColors;
    private List<String> avoidColors;
}