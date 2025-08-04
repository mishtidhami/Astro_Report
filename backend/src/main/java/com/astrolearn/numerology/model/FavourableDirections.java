package com.astrolearn.numerology.model;

import lombok.Data;
import java.util.List;

@Data
public class FavourableDirections {
    private List<String> sleeping;
    private List<String> working;
    private List<String> meditation;
}