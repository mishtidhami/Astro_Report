package com.astrolearn.numerology.model;

import lombok.Data;

@Data
public class NumerologyReport {
    private ClientInfo clientInfo;
    private CoreNumbers coreNumbers;
    private CompatibilityAnalysis compatibilityAnalysis;
    private YogAnalysis yogAnalysis;
    private PositionAnalysis positionAnalysis;
    private NameNumerology nameNumerology;
    private GridAnalysis gridAnalysis;
    private HarmonyScore harmonyScore;
    private UniversalEnergies universalEnergies;
    private DashaPredictions dashaPredictions;
    private Remedies remedies;
    private RudrakshaRecommendation rudrakshaRecommendation;
}