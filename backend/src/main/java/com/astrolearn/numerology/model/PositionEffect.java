package com.astrolearn.numerology.model;

import lombok.Data;

@Data
public class PositionEffect {
    private int position;
    private int digit;
    private String planetaryInfluence;
    private String lifeAreaEffect;
}