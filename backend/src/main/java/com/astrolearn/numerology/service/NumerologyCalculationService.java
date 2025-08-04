package com.astrolearn.numerology.service;

import com.astrolearn.numerology.dto.ClientRequest;
import com.astrolearn.numerology.model.*;
import org.springframework.stereotype.Service;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class NumerologyCalculationService {
    
    private static final Map<Character, Integer> CHALDEAN_CHART = new HashMap<>();
    
    static {
        CHALDEAN_CHART.put('A', 1); CHALDEAN_CHART.put('B', 2); CHALDEAN_CHART.put('C', 3);
        CHALDEAN_CHART.put('D', 4); CHALDEAN_CHART.put('E', 5); CHALDEAN_CHART.put('F', 8);
        CHALDEAN_CHART.put('G', 3); CHALDEAN_CHART.put('H', 5); CHALDEAN_CHART.put('I', 1);
        CHALDEAN_CHART.put('J', 1); CHALDEAN_CHART.put('K', 2); CHALDEAN_CHART.put('L', 3);
        CHALDEAN_CHART.put('M', 4); CHALDEAN_CHART.put('N', 5); CHALDEAN_CHART.put('O', 7);
        CHALDEAN_CHART.put('P', 8); CHALDEAN_CHART.put('Q', 1); CHALDEAN_CHART.put('R', 2);
        CHALDEAN_CHART.put('S', 3); CHALDEAN_CHART.put('T', 4); CHALDEAN_CHART.put('U', 6);
        CHALDEAN_CHART.put('V', 6); CHALDEAN_CHART.put('W', 6); CHALDEAN_CHART.put('X', 5);
        CHALDEAN_CHART.put('Y', 1); CHALDEAN_CHART.put('Z', 7);
    }
    
    public NumerologyReport generateReport(ClientRequest request) {
        NumerologyReport report = new NumerologyReport();
        report.setClientInfo(extractClientInfo(request));
        
        // Core calculations
        report.setMulank(calculateMulank(request.getDateOfBirth()));
        report.setBhagyank(calculateBhagyank(request.getDateOfBirth()));
        report.setDishank(calculateDishank(request.getDateOfBirth()));
        report.setNameNumber(calculateNameNumber(request.getFullName()));
        report.setMobileAnk(calculateMobileAnk(request.getMobileNumber()));
        
        // Additional calculations
        report.setCompatibilityAnalysis(calculateCompatibility(report));
        report.setYogAnalysis(calculateYogAnalysis(request.getMobileNumber()));
        report.setPositionAnalysis(calculatePositionAnalysis(request.getMobileNumber()));
        report.setNameNumerologyTable(calculateNameNumerologyTable(request.getFullName()));
        report.setGridComparisons(calculateGridComparisons(request.getDateOfBirth(), request.getMobileNumber()));
        report.setHarmonyScore(calculateHarmonyScore(report));
        report.setUniversalEnergies(calculateUniversalEnergies(report));
        report.setDashaYogPredictions(calculateDashaYogPredictions(request.getDateOfBirth()));
        report.setRemedies(calculateRemedies(report));
        report.setRudrakshaRecommendations(calculateRudrakshaRecommendations(report));
        
        return report;
    }
    
    private ClientInfo extractClientInfo(ClientRequest request) {
        ClientInfo info = new ClientInfo();
        info.setFullName(request.getFullName());
        info.setDateOfBirth(request.getDateOfBirth());
        info.setTimeOfBirth(request.getTimeOfBirth());
        info.setMobileNumber(request.getMobileNumber());
        info.setGender(request.getGender());
        info.setReportDate(LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        return info;
    }
    
    private CoreNumber calculateMulank(String dateOfBirth) {
        String day = dateOfBirth.split("-")[0];
        int sum = day.chars().map(Character::getNumericValue).sum();
        int reduced = reduceToSingleDigit(sum);
        
        CoreNumber mulank = new CoreNumber();
        mulank.setNumber(reduced);
        mulank.setCalculation("Birth day: " + day + " → " + day.chars()
                .mapToObj(String::valueOf)
                .reduce("", (a, b) -> a + " + " + b).substring(3) + " = " + sum + " → " + reduced);
        mulank.setInterpretation(getMulankInterpretation(reduced));
        return mulank;
    }
    
    private CoreNumber calculateBhagyank(String dateOfBirth) {
        String digits = dateOfBirth.replaceAll("-", "");
        int sum = digits.chars().map(Character::getNumericValue).sum();
        int reduced = reduceToSingleDigit(sum);
        
        CoreNumber bhagyank = new CoreNumber();
        bhagyank.setNumber(reduced);
        bhagyank.setCalculation("DOB: " + dateOfBirth + " → " + digits.chars()
                .mapToObj(String::valueOf)
                .reduce("", (a, b) -> a + " + " + b).substring(3) + " = " + sum + " → " + reduced);
        bhagyank.setInterpretation(getBhagyankInterpretation(reduced));
        return bhagyank;
    }
    
    private CoreNumber calculateDishank(String dateOfBirth) {
        String digits = dateOfBirth.replaceAll("-", "");
        int sum = digits.chars().map(Character::getNumericValue).sum();
        
        CoreNumber dishank = new CoreNumber();
        dishank.setNumber(sum);
        dishank.setCalculation("DOB: " + dateOfBirth + " → " + digits.chars()
                .mapToObj(String::valueOf)
                .reduce("", (a, b) -> a + " + " + b).substring(3) + " = " + sum + " (Master Number preserved)");
        dishank.setInterpretation(getDishankInterpretation(sum));
        return dishank;
    }
    
    private NameNumber calculateNameNumber(String fullName) {
        String name = fullName.toUpperCase().replaceAll("\\s+", "");
        int compound = name.chars()
                .mapToObj(c -> CHALDEAN_CHART.get((char) c))
                .mapToInt(Integer::intValue)
                .sum();
        int reduced = reduceToSingleDigit(compound);
        
        NameNumber nameNumber = new NameNumber();
        nameNumber.setCompound(compound);
        nameNumber.setReduced(reduced);
        nameNumber.setCalculation("Name: " + fullName + " → " + name.chars()
                .mapToObj(c -> CHALDEAN_CHART.get((char) c) + "(" + (char) c + ")")
                .reduce("", (a, b) -> a + " + " + b).substring(3) + " = " + compound + " → " + reduced);
        nameNumber.setInterpretation(getNameNumberInterpretation(reduced));
        return nameNumber;
    }
    
    private CoreNumber calculateMobileAnk(String mobileNumber) {
        int sum = mobileNumber.chars().map(Character::getNumericValue).sum();
        int reduced = reduceToSingleDigit(sum);
        
        CoreNumber mobileAnk = new CoreNumber();
        mobileAnk.setNumber(reduced);
        mobileAnk.setCalculation("Mobile: " + mobileNumber + " → " + mobileNumber.chars()
                .mapToObj(String::valueOf)
                .reduce("", (a, b) -> a + " + " + b).substring(3) + " = " + sum + " → " + reduced);
        mobileAnk.setInterpretation(getMobileAnkInterpretation(reduced));
        return mobileAnk;
    }
    
    private int reduceToSingleDigit(int number) {
        while (number > 9) {
            number = String.valueOf(number).chars().map(Character::getNumericValue).sum();
        }
        return number;
    }
    
    // Interpretation methods
    private String getMulankInterpretation(int number) {
        Map<Integer, String> interpretations = Map.of(
            1, "Natural leader, independent, ambitious",
            2, "Cooperative, diplomatic, peaceful",
            3, "Creative, expressive, optimistic",
            4, "Practical, organized, reliable",
            5, "Adventurous, freedom-loving, versatile",
            6, "Responsible, caring, harmonious",
            7, "Analytical, spiritual, introspective",
            8, "Ambitious, materialistic, authoritative",
            9, "Compassionate, idealistic, humanitarian"
        );
        return interpretations.getOrDefault(number, "Unique energy pattern");
    }
    
    private String getBhagyankInterpretation(int number) {
        return getMulankInterpretation(number); // Same interpretations for Bhagyank
    }
    
    private String getDishankInterpretation(int number) {
        if (number == 11) return "Master Number 11 - Intuitive, spiritual, visionary";
        if (number == 22) return "Master Number 22 - Master builder, practical visionary";
        return getMulankInterpretation(number);
    }
    
    private String getNameNumberInterpretation(int number) {
        return getMulankInterpretation(number);
    }
    
    private String getMobileAnkInterpretation(int number) {
        return getMulankInterpretation(number);
    }
    
    // Additional calculation methods (simplified for brevity)
    private CompatibilityAnalysis calculateCompatibility(NumerologyReport report) {
        CompatibilityAnalysis analysis = new CompatibilityAnalysis();
        // Implementation for compatibility analysis
        return analysis;
    }
    
    private YogAnalysis calculateYogAnalysis(String mobileNumber) {
        YogAnalysis analysis = new YogAnalysis();
        // Implementation for yog analysis
        return analysis;
    }
    
    private PositionAnalysis calculatePositionAnalysis(String mobileNumber) {
        PositionAnalysis analysis = new PositionAnalysis();
        // Implementation for position analysis
        return analysis;
    }
    
    private NameNumerologyTable calculateNameNumerologyTable(String fullName) {
        NameNumerologyTable table = new NameNumerologyTable();
        // Implementation for name numerology table
        return table;
    }
    
    private GridComparisons calculateGridComparisons(String dateOfBirth, String mobileNumber) {
        GridComparisons comparisons = new GridComparisons();
        // Implementation for grid comparisons
        return comparisons;
    }
    
    private HarmonyScore calculateHarmonyScore(NumerologyReport report) {
        HarmonyScore score = new HarmonyScore();
        // Implementation for harmony score
        return score;
    }
    
    private UniversalEnergies calculateUniversalEnergies(NumerologyReport report) {
        UniversalEnergies energies = new UniversalEnergies();
        // Implementation for universal energies
        return energies;
    }
    
    private DashaYogPredictions calculateDashaYogPredictions(String dateOfBirth) {
        DashaYogPredictions predictions = new DashaYogPredictions();
        // Implementation for dasha yog predictions
        return predictions;
    }
    
    private Remedies calculateRemedies(NumerologyReport report) {
        Remedies remedies = new Remedies();
        // Implementation for remedies
        return remedies;
    }
    
    private RudrakshaRecommendations calculateRudrakshaRecommendations(NumerologyReport report) {
        RudrakshaRecommendations recommendations = new RudrakshaRecommendations();
        // Implementation for rudraksha recommendations
        return recommendations;
    }
}