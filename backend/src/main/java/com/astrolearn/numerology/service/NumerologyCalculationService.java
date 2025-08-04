package com.astrolearn.numerology.service;

import com.astrolearn.numerology.dto.ClientRequest;
import com.astrolearn.numerology.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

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
        
        // Core Calculations
        CoreNumbers coreNumbers = calculateCoreNumbers(request);
        report.setCoreNumbers(coreNumbers);
        
        // Compatibility Analysis
        CompatibilityAnalysis compatibility = analyzeCompatibility(coreNumbers, request);
        report.setCompatibilityAnalysis(compatibility);
        
        // Yog Analysis
        YogAnalysis yogAnalysis = analyzeYog(request.getMobileNumber());
        report.setYogAnalysis(yogAnalysis);
        
        // Position Analysis
        PositionAnalysis positionAnalysis = analyzePositions(request.getMobileNumber());
        report.setPositionAnalysis(positionAnalysis);
        
        // Name Numerology
        NameNumerology nameNumerology = calculateNameNumerology(request.getFullName());
        report.setNameNumerology(nameNumerology);
        
        // Grid Analysis
        GridAnalysis gridAnalysis = analyzeGrids(request.getDateOfBirth(), request.getMobileNumber());
        report.setGridAnalysis(gridAnalysis);
        
        // Harmony Score
        HarmonyScore harmonyScore = calculateHarmonyScore(coreNumbers, compatibility);
        report.setHarmonyScore(harmonyScore);
        
        // Universal Energies
        UniversalEnergies universalEnergies = analyzeUniversalEnergies(coreNumbers, request);
        report.setUniversalEnergies(universalEnergies);
        
        // Dasha Predictions
        DashaPredictions dashaPredictions = calculateDashaPredictions(request.getDateOfBirth());
        report.setDashaPredictions(dashaPredictions);
        
        // Remedies
        Remedies remedies = generateRemedies(coreNumbers, compatibility);
        report.setRemedies(remedies);
        
        // Rudraksha
        RudrakshaRecommendation rudraksha = generateRudrakshaRecommendation(coreNumbers);
        report.setRudrakshaRecommendation(rudraksha);
        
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

    private CoreNumbers calculateCoreNumbers(ClientRequest request) {
        CoreNumbers numbers = new CoreNumbers();
        
        // Parse date
        String[] dateParts = request.getDateOfBirth().split("-");
        int day = Integer.parseInt(dateParts[0]);
        int month = Integer.parseInt(dateParts[1]);
        int year = Integer.parseInt(dateParts[2]);
        
        // 1. Mulank (Root Number) - Sum of birth day digits
        numbers.setMulank(reduceToSingleDigit(day));
        numbers.setMulankCalculation("Birth day: " + day + " → " + 
            Arrays.stream(String.valueOf(day).split(""))
                  .mapToInt(Integer::parseInt)
                  .sum() + " → " + numbers.getMulank());
        
        // 2. Bhagyank (Destiny Number) - Sum of all DOB digits
        int bhagyankSum = String.valueOf(day).chars()
                .map(Character::getNumericValue)
                .sum() +
                String.valueOf(month).chars()
                .map(Character::getNumericValue)
                .sum() +
                String.valueOf(year).chars()
                .map(Character::getNumericValue)
                .sum();
        
        numbers.setBhagyank(reduceToSingleDigit(bhagyankSum));
        numbers.setBhagyankCalculation("DOB: " + request.getDateOfBirth() + " → " + 
            bhagyankSum + " → " + numbers.getBhagyank());
        
        // 3. Dishank (Direction Number) - Same as Bhagyank but preserve master numbers
        numbers.setDishank(bhagyankSum == 11 || bhagyankSum == 22 ? bhagyankSum : reduceToSingleDigit(bhagyankSum));
        numbers.setDishankCalculation("Same as Bhagyank but preserving master numbers: " + numbers.getDishank());
        
        // 4. Name Number (Compound M)
        int nameSum = calculateNameSum(request.getFullName());
        numbers.setNameNumber(nameSum);
        numbers.setNameNumberCalculation("Name: " + request.getFullName() + " → " + nameSum);
        
        // 5. MobileAnk
        int mobileSum = request.getMobileNumber().chars()
                .map(Character::getNumericValue)
                .sum();
        numbers.setMobileAnk(reduceToSingleDigit(mobileSum));
        numbers.setMobileAnkCalculation("Mobile: " + request.getMobileNumber() + " → " + 
            mobileSum + " → " + numbers.getMobileAnk());
        
        return numbers;
    }

    private int calculateNameSum(String fullName) {
        return fullName.toUpperCase().replaceAll("\\s", "").chars()
                .mapToObj(ch -> (char) ch)
                .mapToInt(ch -> CHALDEAN_CHART.getOrDefault(ch, 0))
                .sum();
    }

    private int reduceToSingleDigit(int number) {
        while (number > 9 && number != 11 && number != 22) {
            number = String.valueOf(number).chars()
                    .map(Character::getNumericValue)
                    .sum();
        }
        return number;
    }

    private CompatibilityAnalysis analyzeCompatibility(CoreNumbers numbers, ClientRequest request) {
        CompatibilityAnalysis analysis = new CompatibilityAnalysis();
        
        // Name compatibility
        analysis.setNameCompatibility(calculateCompatibility(numbers.getNameNumber(), numbers.getMulank()));
        analysis.setNameCompatibilityWithBhagyank(calculateCompatibility(numbers.getNameNumber(), numbers.getBhagyank()));
        
        // Mobile compatibility
        analysis.setMobileCompatibilityWithMulank(calculateCompatibility(numbers.getMobileAnk(), numbers.getMulank()));
        analysis.setMobileCompatibilityWithBhagyank(calculateCompatibility(numbers.getMobileAnk(), numbers.getBhagyank()));
        
        // Generate suggestions
        analysis.setNameSuggestions(generateNameSuggestions(request.getFullName(), request.getGender(), numbers));
        analysis.setMobileSuggestions(generateMobileSuggestions(request.getMobileNumber(), numbers));
        
        return analysis;
    }

    private String calculateCompatibility(int num1, int num2) {
        int diff = Math.abs(num1 - num2);
        if (diff == 0 || diff == 1) return "Highly Compatible";
        if (diff == 2 || diff == 3) return "Compatible";
        if (diff == 4 || diff == 5) return "Neutral";
        return "Incompatible";
    }

    private List<String> generateNameSuggestions(String fullName, String gender, CoreNumbers numbers) {
        List<String> suggestions = new ArrayList<>();
        String firstName = fullName.split("\\s+")[0];
        
        // Generate variations that maintain pronunciation but change numerology
        String[] variations = {
            firstName + "a", firstName + "h", firstName + "n",
            firstName.substring(0, firstName.length() - 1) + "aa",
            firstName + "aa", firstName + "ah"
        };
        
        for (String variation : variations) {
            int nameSum = calculateNameSum(variation);
            if (calculateCompatibility(nameSum, numbers.getMulank()).equals("Highly Compatible")) {
                suggestions.add(variation);
                if (suggestions.size() >= 3) break;
            }
        }
        
        return suggestions;
    }

    private List<String> generateMobileSuggestions(String mobileNumber, CoreNumbers numbers) {
        List<String> suggestions = new ArrayList<>();
        String prefix = mobileNumber.substring(0, 7);
        
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                for (int k = 0; k < 10; k++) {
                    String newNumber = prefix + i + j + k;
                    int mobileSum = newNumber.chars()
                            .map(Character::getNumericValue)
                            .sum();
                    int mobileAnk = reduceToSingleDigit(mobileSum);
                    
                    if (calculateCompatibility(mobileAnk, numbers.getMulank()).equals("Highly Compatible")) {
                        suggestions.add(newNumber);
                        if (suggestions.size() >= 3) break;
                    }
                }
                if (suggestions.size() >= 3) break;
            }
            if (suggestions.size() >= 3) break;
        }
        
        return suggestions;
    }

    private YogAnalysis analyzeYog(String mobileNumber) {
        YogAnalysis analysis = new YogAnalysis();
        List<String> yogs = new ArrayList<>();
        
        // Analyze consecutive digits
        for (int i = 0; i < mobileNumber.length() - 1; i++) {
            int first = Character.getNumericValue(mobileNumber.charAt(i));
            int second = Character.getNumericValue(mobileNumber.charAt(i + 1));
            
            if (first == second) {
                yogs.add("(" + first + "," + second + ") – Same Number: Repetition Effect");
            } else if (Math.abs(first - second) == 1) {
                yogs.add("(" + first + "," + second + ") – Consecutive: Progressive Energy");
            }
        }
        
        analysis.setYogs(yogs);
        return analysis;
    }

    private PositionAnalysis analyzePositions(String mobileNumber) {
        PositionAnalysis analysis = new PositionAnalysis();
        List<PositionEffect> effects = new ArrayList<>();
        
        for (int i = 0; i < mobileNumber.length(); i++) {
            int digit = Character.getNumericValue(mobileNumber.charAt(i));
            if (digit == 0) continue; // Skip 0 as per requirements
            
            PositionEffect effect = new PositionEffect();
            effect.setPosition(i + 1);
            effect.setDigit(digit);
            effect.setPlanetaryInfluence(getPlanetaryInfluence(digit));
            effect.setLifeAreaEffect(getLifeAreaEffect(digit, i + 1));
            effects.add(effect);
        }
        
        analysis.setEffects(effects);
        return analysis;
    }

    private String getPlanetaryInfluence(int digit) {
        Map<Integer, String> planets = Map.of(
            1, "Sun", 2, "Moon", 3, "Jupiter", 4, "Rahu",
            5, "Mercury", 6, "Venus", 7, "Ketu", 8, "Saturn", 9, "Mars"
        );
        return planets.getOrDefault(digit, "Unknown");
    }

    private String getLifeAreaEffect(int digit, int position) {
        Map<Integer, String> effects = Map.of(
            1, "Leadership & Authority", 2, "Emotions & Intuition", 3, "Wisdom & Knowledge",
            4, "Illusion & Confusion", 5, "Communication & Intelligence", 6, "Love & Harmony",
            7, "Spirituality & Mysticism", 8, "Discipline & Karma", 9, "Energy & Courage"
        );
        return effects.getOrDefault(digit, "General Influence");
    }

    private NameNumerology calculateNameNumerology(String fullName) {
        NameNumerology numerology = new NameNumerology();
        
        // Calculate for full name
        int fullNameSum = calculateNameSum(fullName);
        numerology.setFullNameCompound(fullNameSum);
        numerology.setFullNameReduced(reduceToSingleDigit(fullNameSum));
        
        // Calculate for first name
        String firstName = fullName.split("\\s+")[0];
        int firstNameSum = calculateNameSum(firstName);
        numerology.setFirstNameCompound(firstNameSum);
        numerology.setFirstNameReduced(reduceToSingleDigit(firstNameSum));
        
        // Categorize numbers
        numerology.setLuckyNumbers(Arrays.asList(1, 3, 5, 7, 9));
        numerology.setUnluckyNumbers(Arrays.asList(4, 8));
        numerology.setNeutralNumbers(Arrays.asList(2, 6));
        
        return numerology;
    }

    private GridAnalysis analyzeGrids(String dateOfBirth, String mobileNumber) {
        GridAnalysis analysis = new GridAnalysis();
        
        // LoShu Grid analysis
        analysis.setLoShuGridDOB(createLoShuGrid(dateOfBirth));
        analysis.setLoShuGridMobile(createLoShuGrid(mobileNumber));
        
        // Vedic Grid analysis
        analysis.setVedicGridDOB(createVedicGrid(dateOfBirth));
        analysis.setVedicGridMobile(createVedicGrid(mobileNumber));
        
        return analysis;
    }

    private Grid createLoShuGrid(String input) {
        Grid grid = new Grid();
        grid.setType("LoShu");
        grid.setInput(input);
        
        // Count digits and analyze
        Map<Integer, Integer> digitCount = new HashMap<>();
        for (char c : input.replaceAll("[^0-9]", "").toCharArray()) {
            int digit = Character.getNumericValue(c);
            digitCount.put(digit, digitCount.getOrDefault(digit, 0) + 1);
        }
        
        grid.setRepeatingNumbers(digitCount.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList()));
        
        grid.setMissingNumbers(IntStream.range(1, 10)
                .filter(i -> !digitCount.containsKey(i))
                .boxed()
                .collect(Collectors.toList()));
        
        return grid;
    }

    private Grid createVedicGrid(String input) {
        Grid grid = new Grid();
        grid.setType("Vedic");
        grid.setInput(input);
        
        // Similar analysis for Vedic grid
        Map<Integer, Integer> digitCount = new HashMap<>();
        for (char c : input.replaceAll("[^0-9]", "").toCharArray()) {
            int digit = Character.getNumericValue(c);
            digitCount.put(digit, digitCount.getOrDefault(digit, 0) + 1);
        }
        
        grid.setRepeatingNumbers(digitCount.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList()));
        
        grid.setMissingNumbers(IntStream.range(1, 10)
                .filter(i -> !digitCount.containsKey(i))
                .boxed()
                .collect(Collectors.toList()));
        
        return grid;
    }

    private HarmonyScore calculateHarmonyScore(CoreNumbers numbers, CompatibilityAnalysis compatibility) {
        HarmonyScore score = new HarmonyScore();
        
        int totalScore = 0;
        int maxScore = 5;
        
        // Score based on compatibility levels
        if (compatibility.getNameCompatibility().equals("Highly Compatible")) totalScore++;
        if (compatibility.getNameCompatibilityWithBhagyank().equals("Highly Compatible")) totalScore++;
        if (compatibility.getMobileCompatibilityWithMulank().equals("Highly Compatible")) totalScore++;
        if (compatibility.getMobileCompatibilityWithBhagyank().equals("Highly Compatible")) totalScore++;
        
        // Additional score for balanced numbers
        if (numbers.getMulank() == numbers.getBhagyank()) totalScore++;
        
        score.setScore(totalScore);
        score.setMaxScore(maxScore);
        score.setRating(totalScore >= 4 ? "High Harmony" : totalScore >= 3 ? "Moderate Harmony" : "Low Harmony");
        
        return score;
    }

    private UniversalEnergies analyzeUniversalEnergies(CoreNumbers numbers, ClientRequest request) {
        UniversalEnergies energies = new UniversalEnergies();
        
        // Married Life
        energies.setMarriedLife(analyzeMarriedLife(numbers, request));
        
        // Health
        energies.setHealth(analyzeHealth(numbers));
        
        // Profession
        energies.setProfession(analyzeProfession(numbers));
        
        // Other aspects
        energies.setFavourableDays(analyzeFavourableDays(numbers));
        energies.setFavourableColours(analyzeFavourableColours(numbers));
        energies.setMusic(analyzeMusic(numbers));
        energies.setFavourableDirections(analyzeFavourableDirections(numbers));
        
        return energies;
    }

    private MarriedLife analyzeMarriedLife(CoreNumbers numbers, ClientRequest request) {
        MarriedLife marriedLife = new MarriedLife();
        
        // Determine compatible partner numbers based on core numbers
        List<Integer> compatibleNumbers = new ArrayList<>();
        if (numbers.getMulank() == 1) compatibleNumbers = Arrays.asList(1, 5, 7);
        else if (numbers.getMulank() == 2) compatibleNumbers = Arrays.asList(2, 4, 8);
        else if (numbers.getMulank() == 3) compatibleNumbers = Arrays.asList(3, 6, 9);
        // Add more logic for other numbers
        
        marriedLife.setCompatiblePartnerNumbers(compatibleNumbers);
        marriedLife.setIdealPartnerType("confident, ambitious partner who respects your independence");
        marriedLife.setMarriageOutlook("Your married life is likely to be challenging");
        marriedLife.setTips(Arrays.asList(
            "Practice patience and understanding during conflicts",
            "Focus on compromise and finding middle ground",
            "Seek professional counseling when needed"
        ));
        
        return marriedLife;
    }

    private Health analyzeHealth(CoreNumbers numbers) {
        Health health = new Health();
        health.setHealthTendency("Generally good with focus on mental well-being");
        health.setSuggestions(Arrays.asList(
            "Regular meditation and yoga practice",
            "Balanced diet with fresh fruits and vegetables",
            "Adequate sleep and stress management"
        ));
        return health;
    }

    private Profession analyzeProfession(CoreNumbers numbers) {
        Profession profession = new Profession();
        profession.setBestProfession("Technology and Innovation");
        profession.setReason("Your numbers indicate strong analytical and leadership qualities");
        return profession;
    }

    private FavourableDays analyzeFavourableDays(CoreNumbers numbers) {
        FavourableDays days = new FavourableDays();
        days.setBestDays(Arrays.asList("Tuesday", "Thursday", "Sunday"));
        days.setImportantDecisions("Thursday");
        days.setNewBeginnings("Sunday");
        return days;
    }

    private FavourableColours analyzeFavourableColours(CoreNumbers numbers) {
        FavourableColours colours = new FavourableColours();
        colours.setPrimaryColors(Arrays.asList("Gold", "Orange", "Red"));
        colours.setSecondaryColors(Arrays.asList("Yellow", "Maroon"));
        colours.setAvoidColors(Arrays.asList("Black", "Dark Blue"));
        return colours;
    }

    private Music analyzeMusic(CoreNumbers numbers) {
        Music music = new Music();
        music.setRecommended(Arrays.asList("Classical", "Spiritual", "Upbeat"));
        music.setHealingFrequencies(Arrays.asList("528 Hz", "432 Hz"));
        music.setAvoid(Arrays.asList("Heavy metal", "overly aggressive music"));
        return music;
    }

    private FavourableDirections analyzeFavourableDirections(CoreNumbers numbers) {
        FavourableDirections directions = new FavourableDirections();
        directions.setSleeping(Arrays.asList("South", "East"));
        directions.setWorking(Arrays.asList("North", "East"));
        directions.setMeditation(Arrays.asList("North-East"));
        return directions;
    }

    private DashaPredictions calculateDashaPredictions(String dateOfBirth) {
        DashaPredictions predictions = new DashaPredictions();
        List<YearPrediction> yearPredictions = new ArrayList<>();
        
        // Calculate predictions for years 2025-2028
        for (int year = 2025; year <= 2028; year++) {
            YearPrediction yearPred = new YearPrediction();
            yearPred.setYear(year);
            yearPred.setLuckyNumber(calculateLuckyNumber(year, dateOfBirth));
            yearPred.setLuckyNumberEffect("Enhanced success and positive energy");
            
            List<MonthPrediction> monthPredictions = new ArrayList<>();
            for (int month = 1; month <= 12; month++) {
                MonthPrediction monthPred = new MonthPrediction();
                monthPred.setMonth(month);
                monthPred.setPyr(calculatePYR(year, dateOfBirth));
                monthPred.setPmo(calculatePMO(month));
                monthPred.setMda(calculateMDA(year));
                monthPred.setAda(calculateADA(month));
                monthPred.setSummation(monthPred.getPyr() + monthPred.getPmo() + 
                                     monthPred.getMda() + monthPred.getAda());
                monthPred.setInterpretation(generateMonthInterpretation(monthPred.getSummation()));
                monthPredictions.add(monthPred);
            }
            yearPred.setMonthPredictions(monthPredictions);
            yearPredictions.add(yearPred);
        }
        
        predictions.setYearPredictions(yearPredictions);
        return predictions;
    }

    private int calculateLuckyNumber(int year, String dateOfBirth) {
        // Simple calculation based on year and birth date
        return (year % 9) + 1;
    }

    private int calculatePYR(int year, String dateOfBirth) {
        // Personal Year calculation
        return (year % 9) + 1;
    }

    private int calculatePMO(int month) {
        // Personal Month calculation
        return (month % 9) + 1;
    }

    private int calculateMDA(int year) {
        // Major Dasha calculation
        return (year % 9) + 1;
    }

    private int calculateADA(int month) {
        // Antardasha calculation
        return (month % 9) + 1;
    }

    private String generateMonthInterpretation(int summation) {
        if (summation >= 20) return "Excellent month for new beginnings and success";
        else if (summation >= 15) return "Good month for progress and growth";
        else if (summation >= 10) return "Moderate month with mixed energies";
        else return "Challenging month, focus on patience and stability";
    }

    private Remedies generateRemedies(CoreNumbers numbers, CompatibilityAnalysis compatibility) {
        Remedies remedies = new Remedies();
        
        // General remedies
        remedies.setGeneralRemedies(Arrays.asList(
            "Chant the mantra corresponding to your core number daily",
            "Wear gemstones that align with your planetary ruler",
            "Practice meditation and pranayama regularly",
            "Donate items of the color corresponding to your number",
            "Visit temples on auspicious days"
        ));
        
        // Balancing remedies
        remedies.setBalancingRemedies(Arrays.asList(
            "Perform specific rituals for number harmony",
            "Use crystal therapy for energy balance",
            "Follow dietary recommendations for your number"
        ));
        
        // Prayers and mental tuning
        remedies.setPrayersAndMentalTuning(Arrays.asList(
            "Morning prayers for 15 minutes",
            "Positive affirmations throughout the day",
            "Evening gratitude practice"
        ));
        
        return remedies;
    }

    private RudrakshaRecommendation generateRudrakshaRecommendation(CoreNumbers numbers) {
        RudrakshaRecommendation rudraksha = new RudrakshaRecommendation();
        
        // Determine Rudraksha based on core number
        Map<Integer, String> rudrakshaMap = Map.of(
            1, "1 Mukhi Rudraksha", 2, "2 Mukhi Rudraksha", 3, "3 Mukhi Rudraksha",
            4, "4 Mukhi Rudraksha", 5, "5 Mukhi Rudraksha", 6, "6 Mukhi Rudraksha",
            7, "7 Mukhi Rudraksha", 8, "8 Mukhi Rudraksha", 9, "9 Mukhi Rudraksha"
        );
        
        rudraksha.setRecommendedRudraksha(rudrakshaMap.getOrDefault(numbers.getMulank(), "5 Mukhi Rudraksha"));
        rudraksha.setBenefits(Arrays.asList(
            "Enhances spiritual growth and awareness",
            "Provides protection from negative energies",
            "Improves concentration and focus",
            "Brings peace and harmony",
            "Strengthens willpower and determination"
        ));
        rudraksha.setWearingInstructions("Wear on Monday morning after proper purification");
        
        return rudraksha;
    }
}