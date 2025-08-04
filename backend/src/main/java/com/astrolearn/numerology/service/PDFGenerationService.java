package com.astrolearn.numerology.service;

import com.astrolearn.numerology.model.*;
import com.itextpdf.kernel.colors.Color;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PDFGenerationService {

    private static final Color SPIRITUAL_GREEN = new Color(34, 139, 34);
    private static final Color GOLDEN = new Color(255, 215, 0);
    private static final Color DARK_GREY = new Color(64, 64, 64);

    public byte[] generatePDF(NumerologyReport report) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        // Add title page
        addTitlePage(document, report.getClientInfo());
        
        // Add sections
        addCoreNumbersSection(document, report.getCoreNumbers());
        addCompatibilitySection(document, report.getCompatibilityAnalysis());
        addYogSection(document, report.getYogAnalysis());
        addPositionSection(document, report.getPositionAnalysis());
        addNameNumerologySection(document, report.getNameNumerology());
        addGridSection(document, report.getGridAnalysis());
        addHarmonySection(document, report.getHarmonyScore());
        addUniversalEnergiesSection(document, report.getUniversalEnergies());
        addDashaSection(document, report.getDashaPredictions());
        addRemediesSection(document, report.getRemedies());
        addRudrakshaSection(document, report.getRudrakshaRecommendation());
        
        // Add contact and disclaimer
        addContactAndDisclaimer(document);

        document.close();
        return baos.toByteArray();
    }

    private void addTitlePage(Document document, ClientInfo clientInfo) throws IOException {
        // Title
        Paragraph title = new Paragraph("Name & Mobile Correction Numerology Report")
                .setFontSize(24)
                .setFontColor(SPIRITUAL_GREEN)
                .setTextAlignment(TextAlignment.CENTER)
                .setBold();
        document.add(title);

        // Logo placeholder
        Paragraph logo = new Paragraph("ASTROLEARN")
                .setFontSize(18)
                .setFontColor(GOLDEN)
                .setTextAlignment(TextAlignment.CENTER)
                .setBold();
        document.add(logo);

        // Trusted by text
        Paragraph trusted = new Paragraph("Trusted by 1.75+ million people")
                .setFontSize(12)
                .setFontColor(DARK_GREY)
                .setTextAlignment(TextAlignment.CENTER);
        document.add(trusted);

        // Client info
        Table clientTable = new Table(2);
        clientTable.setWidth(UnitValue.createPercentValue(100));
        
        addTableRow(clientTable, "Full Name:", clientInfo.getFullName());
        addTableRow(clientTable, "Date of Birth:", clientInfo.getDateOfBirth());
        if (clientInfo.getTimeOfBirth() != null) {
            addTableRow(clientTable, "Time of Birth:", clientInfo.getTimeOfBirth());
        }
        addTableRow(clientTable, "Mobile Number:", clientInfo.getMobileNumber());
        addTableRow(clientTable, "Gender:", clientInfo.getGender());
        addTableRow(clientTable, "Report Date:", clientInfo.getReportDate());
        
        document.add(clientTable);

        // Prepared by
        Paragraph preparedBy = new Paragraph("Prepared by: Astrolearn")
                .setFontSize(14)
                .setFontColor(SPIRITUAL_GREEN)
                .setTextAlignment(TextAlignment.CENTER)
                .setBold();
        document.add(preparedBy);

        document.add(new AreaBreak());
    }

    private void addCoreNumbersSection(Document document, CoreNumbers numbers) throws IOException {
        Paragraph sectionTitle = new Paragraph("Section 1: Core Numbers Analysis")
                .setFontSize(18)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(sectionTitle);

        Table numbersTable = new Table(3);
        numbersTable.setWidth(UnitValue.createPercentValue(100));
        
        addTableRow(numbersTable, "Number", "Value", "Calculation");
        addTableRow(numbersTable, "Mulank (Root Number)", String.valueOf(numbers.getMulank()), numbers.getMulankCalculation());
        addTableRow(numbersTable, "Bhagyank (Destiny Number)", String.valueOf(numbers.getBhagyank()), numbers.getBhagyankCalculation());
        addTableRow(numbersTable, "Dishank (Direction Number)", String.valueOf(numbers.getDishank()), numbers.getDishankCalculation());
        addTableRow(numbersTable, "Name Number (Compound M)", String.valueOf(numbers.getNameNumber()), numbers.getNameNumberCalculation());
        addTableRow(numbersTable, "MobileAnk", String.valueOf(numbers.getMobileAnk()), numbers.getMobileAnkCalculation());
        
        document.add(numbersTable);
        document.add(new AreaBreak());
    }

    private void addCompatibilitySection(Document document, CompatibilityAnalysis compatibility) throws IOException {
        Paragraph sectionTitle = new Paragraph("Section 2: Compatibility Analysis")
                .setFontSize(18)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(sectionTitle);

        // Name compatibility
        Paragraph nameTitle = new Paragraph("Name Compatibility")
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(nameTitle);

        Table nameTable = new Table(2);
        nameTable.setWidth(UnitValue.createPercentValue(100));
        addTableRow(nameTable, "With Mulank:", compatibility.getNameCompatibility());
        addTableRow(nameTable, "With Bhagyank:", compatibility.getNameCompatibilityWithBhagyank());
        document.add(nameTable);

        if (!compatibility.getNameSuggestions().isEmpty()) {
            Paragraph suggestions = new Paragraph("Name Suggestions:")
                    .setFontSize(12)
                    .setBold();
            document.add(suggestions);
            
            for (String suggestion : compatibility.getNameSuggestions()) {
                document.add(new Paragraph("• " + suggestion));
            }
        }

        // Mobile compatibility
        Paragraph mobileTitle = new Paragraph("Mobile Number Compatibility")
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(mobileTitle);

        Table mobileTable = new Table(2);
        mobileTable.setWidth(UnitValue.createPercentValue(100));
        addTableRow(mobileTable, "With Mulank:", compatibility.getMobileCompatibilityWithMulank());
        addTableRow(mobileTable, "With Bhagyank:", compatibility.getMobileCompatibilityWithBhagyank());
        document.add(mobileTable);

        if (!compatibility.getMobileSuggestions().isEmpty()) {
            Paragraph suggestions = new Paragraph("Mobile Number Suggestions:")
                    .setFontSize(12)
                    .setBold();
            document.add(suggestions);
            
            for (String suggestion : compatibility.getMobileSuggestions()) {
                document.add(new Paragraph("• " + suggestion));
            }
        }

        document.add(new AreaBreak());
    }

    private void addYogSection(Document document, YogAnalysis yogAnalysis) throws IOException {
        Paragraph sectionTitle = new Paragraph("Section 3: Yog Analysis")
                .setFontSize(18)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(sectionTitle);

        if (!yogAnalysis.getYogs().isEmpty()) {
            for (String yog : yogAnalysis.getYogs()) {
                document.add(new Paragraph("• " + yog));
            }
        } else {
            document.add(new Paragraph("No significant yog combinations found."));
        }

        document.add(new AreaBreak());
    }

    private void addPositionSection(Document document, PositionAnalysis positionAnalysis) throws IOException {
        Paragraph sectionTitle = new Paragraph("Section 4: Position Analysis")
                .setFontSize(18)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(sectionTitle);

        Table positionTable = new Table(4);
        positionTable.setWidth(UnitValue.createPercentValue(100));
        positionTable.addHeaderCell("Position");
        positionTable.addHeaderCell("Digit");
        positionTable.addHeaderCell("Planetary Influence");
        positionTable.addHeaderCell("Life Area Effect");

        for (PositionEffect effect : positionAnalysis.getEffects()) {
            positionTable.addCell(String.valueOf(effect.getPosition()));
            positionTable.addCell(String.valueOf(effect.getDigit()));
            positionTable.addCell(effect.getPlanetaryInfluence());
            positionTable.addCell(effect.getLifeAreaEffect());
        }

        document.add(positionTable);
        document.add(new Paragraph("Note: There is no Planetary Influence and Life Area Effect of '0' in numerology."));
        document.add(new AreaBreak());
    }

    private void addNameNumerologySection(Document document, NameNumerology nameNumerology) throws IOException {
        Paragraph sectionTitle = new Paragraph("Section 5: Name Numerology Tables")
                .setFontSize(18)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(sectionTitle);

        Table nameTable = new Table(3);
        nameTable.setWidth(UnitValue.createPercentValue(100));
        addTableRow(nameTable, "Name Type", "Compound", "Reduced");
        addTableRow(nameTable, "Full Name", String.valueOf(nameNumerology.getFullNameCompound()), String.valueOf(nameNumerology.getFullNameReduced()));
        addTableRow(nameTable, "First Name", String.valueOf(nameNumerology.getFirstNameCompound()), String.valueOf(nameNumerology.getFirstNameReduced()));
        document.add(nameTable);

        // Number categorization
        Paragraph categorization = new Paragraph("Number Categorization:")
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(categorization);

        document.add(new Paragraph("Lucky Numbers: " + nameNumerology.getLuckyNumbers()));
        document.add(new Paragraph("Neutral Numbers: " + nameNumerology.getNeutralNumbers()));
        document.add(new Paragraph("Unlucky Numbers: " + nameNumerology.getUnluckyNumbers()));

        document.add(new AreaBreak());
    }

    private void addGridSection(Document document, GridAnalysis gridAnalysis) throws IOException {
        Paragraph sectionTitle = new Paragraph("Section 6: Grid Comparisons")
                .setFontSize(18)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(sectionTitle);

        // LoShu Grids
        addGridDetails(document, "LoShu Grid - Date of Birth", gridAnalysis.getLoShuGridDOB());
        addGridDetails(document, "LoShu Grid - Mobile Number", gridAnalysis.getLoShuGridMobile());
        addGridDetails(document, "Vedic Grid - Date of Birth", gridAnalysis.getVedicGridDOB());
        addGridDetails(document, "Vedic Grid - Mobile Number", gridAnalysis.getVedicGridMobile());

        document.add(new AreaBreak());
    }

    private void addGridDetails(Document document, String title, Grid grid) throws IOException {
        Paragraph gridTitle = new Paragraph(title)
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(gridTitle);

        Table gridTable = new Table(2);
        gridTable.setWidth(UnitValue.createPercentValue(100));
        addTableRow(gridTable, "Repeating Numbers:", grid.getRepeatingNumbers().toString());
        addTableRow(gridTable, "Missing Numbers:", grid.getMissingNumbers().toString());
        document.add(gridTable);
    }

    private void addHarmonySection(Document document, HarmonyScore harmonyScore) throws IOException {
        Paragraph sectionTitle = new Paragraph("Section 7: Overall Harmony Score")
                .setFontSize(18)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(sectionTitle);

        Paragraph score = new Paragraph("Overall Vibrational Harmony Score: " + 
                harmonyScore.getScore() + "/" + harmonyScore.getMaxScore() + " Stars - " + harmonyScore.getRating())
                .setFontSize(16)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(score);

        if (harmonyScore.getScore() >= 4) {
            document.add(new Paragraph("High harmony will help in achieving success, peace, and positive life outcomes."));
        } else {
            document.add(new Paragraph("To improve harmony: Focus on balancing your numbers through remedies and lifestyle changes."));
        }

        document.add(new AreaBreak());
    }

    private void addUniversalEnergiesSection(Document document, UniversalEnergies energies) throws IOException {
        Paragraph sectionTitle = new Paragraph("Section 8: Universal Energies and Daily Living")
                .setFontSize(18)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(sectionTitle);

        // Married Life
        addSubsection(document, "Married Life", energies.getMarriedLife());
        
        // Health
        addSubsection(document, "Health", energies.getHealth());
        
        // Profession
        addSubsection(document, "Profession", energies.getProfession());
        
        // Other aspects
        addFavourableDays(document, energies.getFavourableDays());
        addFavourableColours(document, energies.getFavourableColours());
        addMusic(document, energies.getMusic());
        addFavourableDirections(document, energies.getFavourableDirections());

        document.add(new AreaBreak());
    }

    private void addSubsection(Document document, String title, Object data) throws IOException {
        Paragraph subsectionTitle = new Paragraph(title)
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(subsectionTitle);

        if (data instanceof MarriedLife) {
            MarriedLife ml = (MarriedLife) data;
            document.add(new Paragraph("Compatible Partner Numbers: " + ml.getCompatiblePartnerNumbers()));
            document.add(new Paragraph("Ideal Partner Type: " + ml.getIdealPartnerType()));
            document.add(new Paragraph("Marriage Outlook: " + ml.getMarriageOutlook()));
            document.add(new Paragraph("Tips:"));
            for (String tip : ml.getTips()) {
                document.add(new Paragraph("• " + tip));
            }
        } else if (data instanceof Health) {
            Health health = (Health) data;
            document.add(new Paragraph("Health Tendency: " + health.getHealthTendency()));
            document.add(new Paragraph("Health Suggestions:"));
            for (String suggestion : health.getSuggestions()) {
                document.add(new Paragraph("• " + suggestion));
            }
        } else if (data instanceof Profession) {
            Profession prof = (Profession) data;
            document.add(new Paragraph("Best Profession: " + prof.getBestProfession()));
            document.add(new Paragraph("Reason: " + prof.getReason()));
        }
    }

    private void addFavourableDays(Document document, FavourableDays days) throws IOException {
        Paragraph title = new Paragraph("Favourable Days")
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(title);

        document.add(new Paragraph("Best Days: " + days.getBestDays()));
        document.add(new Paragraph("For Important Decisions: " + days.getImportantDecisions()));
        document.add(new Paragraph("For New Beginnings: " + days.getNewBeginnings()));
    }

    private void addFavourableColours(Document document, FavourableColours colours) throws IOException {
        Paragraph title = new Paragraph("Favourable Colours")
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(title);

        document.add(new Paragraph("Primary Colors: " + colours.getPrimaryColors()));
        document.add(new Paragraph("Secondary Colors: " + colours.getSecondaryColors()));
        document.add(new Paragraph("Avoid: " + colours.getAvoidColors()));
    }

    private void addMusic(Document document, Music music) throws IOException {
        Paragraph title = new Paragraph("Music")
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(title);

        document.add(new Paragraph("Recommended: " + music.getRecommended()));
        document.add(new Paragraph("Healing Frequencies: " + music.getHealingFrequencies()));
        document.add(new Paragraph("Avoid: " + music.getAvoid()));
    }

    private void addFavourableDirections(Document document, FavourableDirections directions) throws IOException {
        Paragraph title = new Paragraph("Favourable Directions")
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(title);

        document.add(new Paragraph("Sleeping: " + directions.getSleeping()));
        document.add(new Paragraph("Working: " + directions.getWorking()));
        document.add(new Paragraph("Meditation: " + directions.getMeditation()));
    }

    private void addDashaSection(Document document, DashaPredictions dashaPredictions) throws IOException {
        Paragraph sectionTitle = new Paragraph("Section 9: Dasha Yog Predictions")
                .setFontSize(18)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(sectionTitle);

        for (YearPrediction yearPred : dashaPredictions.getYearPredictions()) {
            Paragraph yearTitle = new Paragraph("Year " + yearPred.getYear())
                    .setFontSize(14)
                    .setFontColor(GOLDEN)
                    .setBold();
            document.add(yearTitle);

            document.add(new Paragraph("Lucky Number: " + yearPred.getLuckyNumber() + " - " + yearPred.getLuckyNumberEffect()));

            Table monthTable = new Table(7);
            monthTable.setWidth(UnitValue.createPercentValue(100));
            monthTable.addHeaderCell("Month");
            monthTable.addHeaderCell("PYR");
            monthTable.addHeaderCell("PMO");
            monthTable.addHeaderCell("MDA");
            monthTable.addHeaderCell("ADA");
            monthTable.addHeaderCell("Summation");
            monthTable.addHeaderCell("Interpretation");

            for (MonthPrediction monthPred : yearPred.getMonthPredictions()) {
                monthTable.addCell(String.valueOf(monthPred.getMonth()));
                monthTable.addCell(String.valueOf(monthPred.getPyr()));
                monthTable.addCell(String.valueOf(monthPred.getPmo()));
                monthTable.addCell(String.valueOf(monthPred.getMda()));
                monthTable.addCell(String.valueOf(monthPred.getAda()));
                monthTable.addCell(String.valueOf(monthPred.getSummation()));
                monthTable.addCell(monthPred.getInterpretation());
            }

            document.add(monthTable);
        }

        document.add(new Paragraph("Legend: PYR = Personal Year, PMO = Personal Month, MDA = Major Dasha, ADA = Antardasha"));
        document.add(new AreaBreak());
    }

    private void addRemediesSection(Document document, Remedies remedies) throws IOException {
        Paragraph sectionTitle = new Paragraph("Section 10: Remedies Section")
                .setFontSize(18)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(sectionTitle);

        Paragraph generalTitle = new Paragraph("General Remedies:")
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(generalTitle);

        for (String remedy : remedies.getGeneralRemedies()) {
            document.add(new Paragraph("• " + remedy));
        }

        Paragraph balancingTitle = new Paragraph("Balancing Remedies:")
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(balancingTitle);

        for (String remedy : remedies.getBalancingRemedies()) {
            document.add(new Paragraph("• " + remedy));
        }

        Paragraph prayersTitle = new Paragraph("Prayers and Mental Tuning:")
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(prayersTitle);

        for (String prayer : remedies.getPrayersAndMentalTuning()) {
            document.add(new Paragraph("• " + prayer));
        }

        document.add(new AreaBreak());
    }

    private void addRudrakshaSection(Document document, RudrakshaRecommendation rudraksha) throws IOException {
        Paragraph sectionTitle = new Paragraph("Section 11: Rudraksha Recommendations")
                .setFontSize(18)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(sectionTitle);

        document.add(new Paragraph("Recommended Rudraksha: " + rudraksha.getRecommendedRudraksha()));
        document.add(new Paragraph("Based on your core number for optimal benefits."));

        Paragraph benefitsTitle = new Paragraph("Key Benefits:")
                .setFontSize(14)
                .setFontColor(GOLDEN)
                .setBold();
        document.add(benefitsTitle);

        for (String benefit : rudraksha.getBenefits()) {
            document.add(new Paragraph("• " + benefit));
        }

        document.add(new Paragraph("Wearing Instructions: " + rudraksha.getWearingInstructions()));
        document.add(new AreaBreak());
    }

    private void addContactAndDisclaimer(Document document) throws IOException {
        Paragraph contactTitle = new Paragraph("Contact Information")
                .setFontSize(16)
                .setFontColor(SPIRITUAL_GREEN)
                .setBold();
        document.add(contactTitle);

        document.add(new Paragraph("Business Contact: [Your Business Contact Details]"));
        document.add(new Paragraph("Email: [Your Email]"));
        document.add(new Paragraph("Phone: [Your Phone]"));
        document.add(new Paragraph("Website: [Your Website]"));

        Paragraph disclaimerTitle = new Paragraph("Professional Disclaimer")
                .setFontSize(14)
                .setFontColor(DARK_GREY)
                .setBold();
        document.add(disclaimerTitle);

        document.add(new Paragraph("This numerological analysis is provided for guidance and educational purposes only. " +
                "Individual results may vary based on personal circumstances, free will, and other astrological factors. " +
                "This report should not be considered as definitive predictions but rather as insights to help you make informed decisions. " +
                "For personalized consultation and detailed analysis, please contact our certified numerologists."));
    }

    private void addTableRow(Table table, String... values) {
        for (String value : values) {
            table.addCell(value);
        }
    }
}