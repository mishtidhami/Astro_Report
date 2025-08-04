# Name & Mobile Correction Numerology Report Generator

A comprehensive web application for generating personalized Name & Mobile Correction Numerology Reports with professional PDF output and beautiful user interface.

## 🌟 Features

### Core Numerology Calculations
- **Mulank (Root Number)**: Sum of birth day digits
- **Bhagyank (Destiny Number)**: Sum of all DOB digits
- **Dishank (Direction Number)**: Preserves master numbers (11, 22)
- **Name Number (Compound M)**: Chaldean numerology calculation
- **MobileAnk**: Sum of mobile number digits

### Comprehensive Analysis
- **Compatibility Analysis**: Name and mobile number compatibility
- **Yog Analysis**: Number combinations and effects
- **Position Analysis**: Impact of digits in mobile number positions
- **Grid Comparisons**: LoShu and Vedic grid analysis
- **Universal Energies**: Married life, health, profession insights
- **Dasha Predictions**: Yearly and monthly predictions (2025-2028)
- **Remedies & Recommendations**: Personalized remedies and Rudraksha suggestions

### Professional Output
- **PDF Generation**: Professional reports with spiritual aesthetics
- **Interactive Reports**: Web-based report viewer
- **Print Support**: High-quality print output
- **Email Delivery**: Optional email delivery

## 🏗️ Architecture

### Backend (Spring Boot)
- **Java 17** with Spring Boot 3.2.0
- **RESTful API** with comprehensive validation
- **PDF Generation** using iText7
- **CORS Support** for frontend integration
- **Professional Layout** with spiritual color scheme

### Frontend (React)
- **React 18** with modern hooks
- **Styled Components** for beautiful UI
- **Framer Motion** for smooth animations
- **React Hook Form** for validation
- **Responsive Design** for all devices

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- Maven 3.6 or higher

### Backend Setup
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### Frontend Setup
```bash
cd frontend
npm install
npm start
```

### Access Application
- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080
- **Health Check**: http://localhost:8080/api/numerology/health

## 📋 API Documentation

### Generate Report
```http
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
```http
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

## 📊 Report Sections

1. **Core Numbers Analysis**: Mulank, Bhagyank, Dishank, Name Number, MobileAnk
2. **Compatibility Analysis**: Name and mobile compatibility with suggestions
3. **Yog Analysis**: Number combinations and their effects
4. **Position Analysis**: Impact of specific digits in positions
5. **Name Numerology Tables**: Letter-to-number conversions
6. **Grid Comparisons**: LoShu and Vedic grid analysis
7. **Overall Harmony Score**: 5-star rating system
8. **Universal Energies**: Married life, health, profession, daily living
9. **Dasha Yog Predictions**: 2025-2028 yearly and monthly predictions
10. **Remedies Section**: General and specific remedies
11. **Rudraksha Recommendations**: Personalized Rudraksha suggestions

## 🎨 Design Features

### Spiritual Color Scheme
- **Primary Green**: #228B22 (Spiritual Green)
- **Secondary Green**: #32CD32 (Lime Green)
- **Golden**: #FFD700 (Gold)
- **White**: #FFFFFF
- **Grey**: #808080

### UI/UX Features
- **Glassmorphism**: Backdrop blur effects
- **Gradients**: Spiritual color gradients
- **Animations**: Smooth Framer Motion animations
- **Responsive**: Mobile-first design
- **Professional**: Astrolearn branding

## 🔧 Technology Stack

### Backend
- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Web & Validation**
- **iText7** (PDF Generation)
- **Lombok**
- **Apache Commons**

### Frontend
- **React 18.2.0**
- **React Router DOM 6.11.2**
- **React Hook Form 7.44.3**
- **Styled Components 5.3.10**
- **Framer Motion 10.12.16**
- **React Icons 4.10.1**
- **Axios 1.4.0**
- **React Toastify 9.1.3**

## 📁 Project Structure

```
numerology-report-generator/
├── backend/
│   ├── src/main/java/com/astrolearn/numerology/
│   │   ├── NumerologyReportApplication.java
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── model/
│   │   └── service/
│   ├── src/main/resources/
│   └── pom.xml
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── App.js
│   │   └── index.js
│   ├── public/
│   └── package.json
└── README.md
```

## 🧮 Numerology Calculations

### Core Numbers Formula
1. **Mulank**: Sum of birth day digits → reduce to single digit
2. **Bhagyank**: Sum of all DOB digits → reduce to single digit
3. **Dishank**: Same as Bhagyank but preserve master numbers (11, 22)
4. **Name Number**: Chaldean chart calculation for full name
5. **MobileAnk**: Sum of mobile number digits → reduce to single digit

### Chaldean Numerology Chart
```
A=1, B=2, C=3, D=4, E=5, F=8, G=3, H=5, I=1, J=1, K=2, L=3,
M=4, N=5, O=7, P=8, Q=1, R=2, S=3, T=4, U=6, V=6, W=6, X=5,
Y=1, Z=7
```

## 🔒 Validation Rules

### Required Fields
- **Full Name**: Letters and spaces only
- **Date of Birth**: DD-MM-YYYY format
- **Mobile Number**: 10 digits starting with 6-9
- **Gender**: Male/Female/Other

### Optional Fields
- **Time of Birth**: HH:MM format (24-hour)

## 🚀 Deployment

### Backend Deployment
```bash
# Build JAR
mvn clean package

# Run JAR
java -jar target/numerology-report-generator-1.0.0.jar

# Docker
docker build -t numerology-backend .
docker run -p 8080:8080 numerology-backend
```

### Frontend Deployment
```bash
# Build for production
npm run build

# Deploy to static hosting
# Netlify, Vercel, GitHub Pages, AWS S3
```

## 🧪 Testing

### Backend Testing
```bash
cd backend
mvn test
```

### Frontend Testing
```bash
cd frontend
npm test
```

## 📈 Performance

### Backend Optimizations
- **Caching**: Response caching for calculations
- **Validation**: Comprehensive input validation
- **Error Handling**: Graceful error handling
- **Logging**: Detailed logging for debugging

### Frontend Optimizations
- **Code Splitting**: Route-based code splitting
- **Bundle Optimization**: Tree shaking and minification
- **Lazy Loading**: Component lazy loading
- **Image Optimization**: Optimized images and lazy loading

## 🔐 Security

### Backend Security
- **Input Validation**: Comprehensive validation
- **CORS**: Cross-origin request handling
- **Error Handling**: Secure error messages
- **Logging**: Security event logging

### Frontend Security
- **Input Sanitization**: XSS prevention
- **HTTPS**: Secure communication
- **CSP**: Content Security Policy
- **Validation**: Client-side validation

## 📱 Browser Support

- **Chrome**: 90+
- **Firefox**: 88+
- **Safari**: 14+
- **Edge**: 90+

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Support

For support and questions:
- **Email**: support@astrolearn.com
- **Documentation**: [Backend README](backend/README.md) | [Frontend README](frontend/README.md)
- **Issues**: GitHub Issues

## 🙏 Acknowledgments

- **Astrolearn**: For the numerology expertise and requirements
- **Spring Boot**: For the robust backend framework
- **React**: For the modern frontend framework
- **iText7**: For professional PDF generation
- **Framer Motion**: For beautiful animations

---

**Trusted by 1.75+ million people** ✨