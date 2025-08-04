import React from 'react';
import { Link } from 'react-router-dom';
import styled from 'styled-components';
import { motion } from 'framer-motion';
import { FaStar, FaUser, FaFileAlt, FaDownload, FaEnvelope, FaShieldAlt, FaChartLine, FaHeart } from 'react-icons/fa';

const HomeContainer = styled.div`
  text-align: center;
  padding: 2rem 0;
`;

const HeroSection = styled(motion.div)`
  margin-bottom: 4rem;
`;

const HeroTitle = styled.h1`
  font-size: 3.5rem;
  color: #FFD700;
  margin-bottom: 1rem;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.3);
`;

const HeroSubtitle = styled.p`
  font-size: 1.3rem;
  color: white;
  margin-bottom: 2rem;
  max-width: 600px;
  margin-left: auto;
  margin-right: auto;
`;

const CTAButton = styled(motion.button)`
  background: linear-gradient(135deg, #FFD700 0%, #FFA500 100%);
  color: #333;
  border: none;
  padding: 1rem 2rem;
  font-size: 1.2rem;
  font-weight: bold;
  border-radius: 50px;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 4px 15px rgba(255, 215, 0, 0.3);
  
  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 6px 20px rgba(255, 215, 0, 0.4);
  }
`;

const FeaturesSection = styled.div`
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 2rem;
  margin: 4rem 0;
`;

const FeatureCard = styled(motion.div)`
  background: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 15px;
  padding: 2rem;
  border: 1px solid rgba(255, 255, 255, 0.2);
  
  h3 {
    color: #FFD700;
    font-size: 1.5rem;
    margin-bottom: 1rem;
  }
  
  p {
    color: white;
    line-height: 1.6;
  }
  
  .feature-icon {
    font-size: 3rem;
    color: #FFD700;
    margin-bottom: 1rem;
  }
`;

const StatsSection = styled.div`
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 2rem;
  margin: 4rem 0;
`;

const StatCard = styled(motion.div)`
  background: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 10px;
  padding: 1.5rem;
  border: 1px solid rgba(255, 255, 255, 0.2);
  
  .stat-number {
    font-size: 2.5rem;
    font-weight: bold;
    color: #FFD700;
    margin-bottom: 0.5rem;
  }
  
  .stat-label {
    color: white;
    font-size: 1rem;
  }
`;

const HowItWorksSection = styled.div`
  margin: 4rem 0;
`;

const StepsContainer = styled.div`
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 2rem;
  margin-top: 2rem;
`;

const StepCard = styled(motion.div)`
  background: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 15px;
  padding: 2rem;
  border: 1px solid rgba(255, 255, 255, 0.2);
  text-align: center;
  
  .step-number {
    background: #FFD700;
    color: #333;
    width: 40px;
    height: 40px;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
    font-weight: bold;
    margin: 0 auto 1rem;
  }
  
  h4 {
    color: #FFD700;
    margin-bottom: 1rem;
  }
  
  p {
    color: white;
    line-height: 1.6;
  }
`;

const Home = () => {
  return (
    <HomeContainer>
      <HeroSection
        initial={{ opacity: 0, y: 50 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.8 }}
      >
        <HeroTitle>Name & Mobile Correction Numerology Report</HeroTitle>
        <HeroSubtitle>
          Discover the hidden meanings behind your name and mobile number. 
          Get personalized insights and corrections for a harmonious life.
        </HeroSubtitle>
        <Link to="/generate">
          <CTAButton
            whileHover={{ scale: 1.05 }}
            whileTap={{ scale: 0.95 }}
          >
            Generate Your Report Now
          </CTAButton>
        </Link>
      </HeroSection>

      <FeaturesSection>
        <FeatureCard
          initial={{ opacity: 0, x: -50 }}
          animate={{ opacity: 1, x: 0 }}
          transition={{ duration: 0.6, delay: 0.2 }}
        >
          <FaShieldAlt className="feature-icon" />
          <h3>Accurate Calculations</h3>
          <p>Based on ancient Chaldean numerology principles with precise mathematical formulas for authentic results.</p>
        </FeatureCard>

        <FeatureCard
          initial={{ opacity: 0, x: -50 }}
          animate={{ opacity: 1, x: 0 }}
          transition={{ duration: 0.6, delay: 0.4 }}
        >
          <FaChartLine className="feature-icon" />
          <h3>Comprehensive Analysis</h3>
          <p>11 detailed sections covering core numbers, compatibility, predictions, and personalized remedies.</p>
        </FeatureCard>

        <FeatureCard
          initial={{ opacity: 0, x: -50 }}
          animate={{ opacity: 1, x: 0 }}
          transition={{ duration: 0.6, delay: 0.6 }}
        >
          <FaHeart className="feature-icon" />
          <h3>Personalized Insights</h3>
          <p>Get specific recommendations for name corrections, mobile number changes, and life improvements.</p>
        </FeatureCard>
      </FeaturesSection>

      <StatsSection>
        <StatCard
          initial={{ opacity: 0, y: 30 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.6, delay: 0.8 }}
        >
          <div className="stat-number">1.75M+</div>
          <div className="stat-label">Trusted Users</div>
        </StatCard>

        <StatCard
          initial={{ opacity: 0, y: 30 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.6, delay: 1.0 }}
        >
          <div className="stat-number">11</div>
          <div className="stat-label">Detailed Sections</div>
        </StatCard>

        <StatCard
          initial={{ opacity: 0, y: 30 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.6, delay: 1.2 }}
        >
          <div className="stat-number">99%</div>
          <div className="stat-label">Accuracy Rate</div>
        </StatCard>

        <StatCard
          initial={{ opacity: 0, y: 30 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.6, delay: 1.4 }}
        >
          <div className="stat-number">24/7</div>
          <div className="stat-label">Instant Reports</div>
        </StatCard>
      </StatsSection>

      <HowItWorksSection>
        <motion.h2
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          transition={{ duration: 0.6, delay: 1.6 }}
          style={{ color: '#FFD700', fontSize: '2.5rem', marginBottom: '1rem' }}
        >
          How It Works
        </motion.h2>
        <motion.p
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          transition={{ duration: 0.6, delay: 1.8 }}
          style={{ color: 'white', fontSize: '1.2rem', marginBottom: '2rem' }}
        >
          Get your personalized numerology report in just 3 simple steps
        </motion.p>

        <StepsContainer>
          <StepCard
            initial={{ opacity: 0, y: 30 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.6, delay: 2.0 }}
          >
            <div className="step-number">1</div>
            <h4>Enter Your Details</h4>
            <p>Provide your full name, date of birth, mobile number, and gender for accurate analysis.</p>
          </StepCard>

          <StepCard
            initial={{ opacity: 0, y: 30 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.6, delay: 2.2 }}
          >
            <div className="step-number">2</div>
            <h4>Instant Calculation</h4>
            <p>Our advanced algorithms calculate your core numbers and analyze compatibility instantly.</p>
          </StepCard>

          <StepCard
            initial={{ opacity: 0, y: 30 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.6, delay: 2.4 }}
          >
            <div className="step-number">3</div>
            <h4>Download Report</h4>
            <p>Receive your comprehensive PDF report with detailed analysis and personalized recommendations.</p>
          </StepCard>
        </StepsContainer>
      </HowItWorksSection>
    </HomeContainer>
  );
};

export default Home;