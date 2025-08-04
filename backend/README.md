# Numerology Report Generator - Backend

A comprehensive Spring Boot application for generating personalized Name & Mobile Correction Numerology Reports.

## Features

- **Core Numerology Calculations**: Mulank, Bhagyank, Dishank, Name Number, MobileAnk
- **Compatibility Analysis**: Name and mobile number compatibility with core numbers
- **Yog Analysis**: Identification of number combinations and their effects
- **Position Analysis**: Impact of specific digits in mobile number positions
- **Grid Analysis**: LoShu and Vedic grid comparisons
- **Universal Energies**: Married life, health, profession, and daily living insights
- **Dasha Predictions**: Yearly and monthly predictions (2025-2028)
- **Remedies & Recommendations**: Personalized remedies and Rudraksha suggestions
- **PDF Generation**: Professional PDF reports with spiritual aesthetics

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Web**
- **Spring Validation**
- **iText7** (PDF Generation)
- **Lombok**
- **Apache Commons**

## API Endpoints

### Generate Report
```
POST /api/numerology/generate-report
Content-Type: application/json

{
  "fullName": "John Doe",
  "dateOfBirth": "15-03-1990",
  "timeOfBirth": "14:30",
  "mobileNumber": "9876543210",
  "gender": "Male"
}
```

### Download PDF
```
POST /api/numerology/generate-pdf
Content-Type: application/json

{
  "fullName": "John Doe",
  "dateOfBirth": "15-03-1990",
  "timeOfBirth": "14:30",
  "mobileNumber": "9876543210",
  "gender": "Male"
}
```

### Health Check
```
GET /api/numerology/health
```

## Installation & Setup

1. **Prerequisites**
   - Java 17 or higher
   - Maven 3.6 or higher

2. **Clone and Build**
   ```bash
   cd backend
   mvn clean install
   ```

3. **Run Application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access Application**
   - Backend API: http://localhost:8080
   - Health Check: http://localhost:8080/api/numerology/health

## Configuration

The application uses the following default configuration:

- **Port**: 8080
- **Context Path**: /api
- **CORS**: Enabled for http://localhost:3000
- **Validation**: Enabled
- **Logging**: DEBUG level for application packages

## Numerology Calculations

### Core Numbers

1. **Mulank (Root Number)**
   - Sum of birth day digits
   - Reduced to single digit (1-9)

2. **Bhagyank (Destiny Number)**
   - Sum of all DOB digits
   - Reduced to single digit

3. **Dishank (Direction Number)**
   - Same as Bhagyank but preserves master numbers (11, 22)

4. **Name Number (Compound M)**
   - Uses Chaldean numerology chart
   - Calculated for full name

5. **MobileAnk**
   - Sum of all mobile number digits
   - Reduced to single digit

### Compatibility Analysis

- Compares Name Number with Mulank and Bhagyank
- Compares MobileAnk with Mulank and Bhagyank
- Provides compatibility ratings: Highly Compatible/Compatible/Neutral/Incompatible
- Suggests name and mobile number corrections

## Report Sections

1. **Core Numbers Analysis**
2. **Compatibility Analysis**
3. **Yog Analysis**
4. **Position Analysis**
5. **Name Numerology Tables**
6. **Grid Comparisons**
7. **Overall Harmony Score**
8. **Universal Energies and Daily Living**
9. **Dasha Yog Predictions**
10. **Remedies Section**
11. **Rudraksha Recommendations**

## PDF Generation

The application generates professional PDF reports with:

- Spiritual color scheme (green/white/grey/golden)
- Professional layout with headers and footers
- Tables with clear borders and alternating row colors
- Logo placement and branding
- All 11 sections with detailed analysis

## Error Handling

- Input validation with detailed error messages
- Graceful error handling for calculation failures
- CORS configuration for frontend integration
- Comprehensive logging for debugging

## Development

### Project Structure
```
src/main/java/com/astrolearn/numerology/
├── NumerologyReportApplication.java
├── controller/
│   └── NumerologyController.java
├── dto/
│   └── ClientRequest.java
├── model/
│   ├── NumerologyReport.java
│   ├── ClientInfo.java
│   ├── CoreNumbers.java
│   ├── CompatibilityAnalysis.java
│   ├── YogAnalysis.java
│   ├── PositionAnalysis.java
│   ├── NameNumerology.java
│   ├── GridAnalysis.java
│   ├── HarmonyScore.java
│   ├── UniversalEnergies.java
│   ├── DashaPredictions.java
│   ├── Remedies.java
│   └── RudrakshaRecommendation.java
└── service/
    ├── NumerologyCalculationService.java
    └── PDFGenerationService.java
```

### Adding New Features

1. **New Calculation**: Add method to `NumerologyCalculationService`
2. **New Model**: Create model class in `model` package
3. **New Endpoint**: Add method to `NumerologyController`
4. **PDF Integration**: Update `PDFGenerationService`

## Testing

Run tests with:
```bash
mvn test
```

## Deployment

### Docker
```bash
docker build -t numerology-backend .
docker run -p 8080:8080 numerology-backend
```

### Production
1. Build JAR: `mvn clean package`
2. Run: `java -jar target/numerology-report-generator-1.0.0.jar`

## License

This project is licensed under the MIT License.

## Support

For support and questions, please contact the development team.