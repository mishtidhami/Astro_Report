import React, { useState } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import styled from 'styled-components';
import { motion } from 'framer-motion';
import { FaStar, FaDownload, FaArrowLeft, FaChevronDown, FaChevronUp } from 'react-icons/fa';

const ReportContainer = styled.div`
  max-width: 1200px;
  margin: 0 auto;
  padding: 2rem;
`;

const ReportHeader = styled.div`
  text-align: center;
  margin-bottom: 3rem;
`;

const ReportTitle = styled.h1`
  color: #FFD700;
  font-size: 2.5rem;
  margin-bottom: 1rem;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.3);
`;

const ClientInfo = styled.div`
  background: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 15px;
  padding: 2rem;
  margin-bottom: 2rem;
  border: 1px solid rgba(255, 255, 255, 0.2);
`;

const InfoGrid = styled.div`
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 1rem;
`;

const InfoItem = styled.div`
  text-align: center;
  
  .label {
    color: #FFD700;
    font-weight: bold;
    font-size: 0.9rem;
    margin-bottom: 0.5rem;
  }
  
  .value {
    color: white;
    font-size: 1.1rem;
  }
`;

const Section = styled(motion.div)`
  background: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 15px;
  padding: 2rem;
  margin-bottom: 2rem;
  border: 1px solid rgba(255, 255, 255, 0.2);
`;

const SectionHeader = styled.div`
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1.5rem;
  cursor: pointer;
  
  h3 {
    color: #FFD700;
    font-size: 1.5rem;
    margin: 0;
  }
  
  .toggle-icon {
    color: #FFD700;
    font-size: 1.2rem;
  }
`;

const SectionContent = styled(motion.div)`
  color: white;
  line-height: 1.6;
`;

const Table = styled.table`
  width: 100%;
  border-collapse: collapse;
  margin: 1rem 0;
  
  th, td {
    padding: 1rem;
    text-align: left;
    border-bottom: 1px solid rgba(255, 255, 255, 0.2);
  }
  
  th {
    background: rgba(255, 215, 0, 0.2);
    color: #FFD700;
    font-weight: bold;
  }
  
  td {
    color: white;
  }
`;

const NumberCard = styled.div`
  background: rgba(255, 215, 0, 0.1);
  border: 1px solid rgba(255, 215, 0, 0.3);
  border-radius: 10px;
  padding: 1.5rem;
  margin: 1rem 0;
  
  .number-name {
    color: #FFD700;
    font-weight: bold;
    font-size: 1.2rem;
    margin-bottom: 0.5rem;
  }
  
  .number-value {
    color: white;
    font-size: 2rem;
    font-weight: bold;
    margin-bottom: 0.5rem;
  }
  
  .calculation {
    color: rgba(255, 255, 255, 0.8);
    font-size: 0.9rem;
    font-style: italic;
  }
`;

const CompatibilityCard = styled.div`
  background: rgba(34, 139, 34, 0.1);
  border: 1px solid rgba(34, 139, 34, 0.3);
  border-radius: 10px;
  padding: 1.5rem;
  margin: 1rem 0;
  
  .compatibility-type {
    color: #32CD32;
    font-weight: bold;
    font-size: 1.1rem;
    margin-bottom: 0.5rem;
  }
  
  .compatibility-status {
    color: white;
    font-size: 1.2rem;
    font-weight: bold;
    margin-bottom: 0.5rem;
  }
  
  .suggestions {
    color: rgba(255, 255, 255, 0.8);
    font-size: 0.9rem;
  }
`;

const ButtonGroup = styled.div`
  display: flex;
  gap: 1rem;
  justify-content: center;
  margin: 2rem 0;
  flex-wrap: wrap;
`;

const Button = styled(motion.button)`
  padding: 1rem 2rem;
  border: none;
  border-radius: 50px;
  font-size: 1.1rem;
  font-weight: bold;
  cursor: pointer;
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  gap: 0.5rem;
  
  &.primary {
    background: linear-gradient(135deg, #FFD700 0%, #FFA500 100%);
    color: #333;
    box-shadow: 0 4px 15px rgba(255, 215, 0, 0.3);
    
    &:hover {
      transform: translateY(-2px);
      box-shadow: 0 6px 20px rgba(255, 215, 0, 0.4);
    }
  }
  
  &.secondary {
    background: linear-gradient(135deg, #228B22 0%, #32CD32 100%);
    color: white;
    box-shadow: 0 4px 15px rgba(34, 139, 34, 0.3);
    
    &:hover {
      transform: translateY(-2px);
      box-shadow: 0 6px 20px rgba(34, 139, 34, 0.4);
    }
  }
`;

const ReportViewer = () => {
  const location = useLocation();
  const navigate = useNavigate();
  const [expandedSections, setExpandedSections] = useState(new Set(['core-numbers', 'compatibility']));
  
  const reportData = location.state?.reportData;

  if (!reportData) {
    return (
      <ReportContainer>
        <div style={{ textAlign: 'center', color: 'white' }}>
          <h2>No Report Data Available</h2>
          <p>Please generate a report first.</p>
          <Button onClick={() => navigate('/generate')} className="primary">
            <FaArrowLeft />
            Go to Form
          </Button>
        </div>
      </ReportContainer>
    );
  }

  const toggleSection = (sectionId) => {
    const newExpanded = new Set(expandedSections);
    if (newExpanded.has(sectionId)) {
      newExpanded.delete(sectionId);
    } else {
      newExpanded.add(sectionId);
    }
    setExpandedSections(newExpanded);
  };

  const renderCoreNumbers = () => (
    <Section
      initial={{ opacity: 0, y: 20 }}
      animate={{ opacity: 1, y: 0 }}
      transition={{ duration: 0.6 }}
    >
      <SectionHeader onClick={() => toggleSection('core-numbers')}>
        <h3>Section 1: Core Numbers Analysis</h3>
        {expandedSections.has('core-numbers') ? <FaChevronUp className="toggle-icon" /> : <FaChevronDown className="toggle-icon" />}
      </SectionHeader>
      
      {expandedSections.has('core-numbers') && (
        <SectionContent
          initial={{ opacity: 0, height: 0 }}
          animate={{ opacity: 1, height: 'auto' }}
          transition={{ duration: 0.3 }}
        >
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(300px, 1fr))', gap: '1rem' }}>
            <NumberCard>
              <div className="number-name">Mulank (Root Number)</div>
              <div className="number-value">{reportData.coreNumbers.mulank}</div>
              <div className="calculation">{reportData.coreNumbers.mulankCalculation}</div>
            </NumberCard>
            
            <NumberCard>
              <div className="number-name">Bhagyank (Destiny Number)</div>
              <div className="number-value">{reportData.coreNumbers.bhagyank}</div>
              <div className="calculation">{reportData.coreNumbers.bhagyankCalculation}</div>
            </NumberCard>
            
            <NumberCard>
              <div className="number-name">Dishank (Direction Number)</div>
              <div className="number-value">{reportData.coreNumbers.dishank}</div>
              <div className="calculation">{reportData.coreNumbers.dishankCalculation}</div>
            </NumberCard>
            
            <NumberCard>
              <div className="number-name">Name Number (Compound M)</div>
              <div className="number-value">{reportData.coreNumbers.nameNumber}</div>
              <div className="calculation">{reportData.coreNumbers.nameNumberCalculation}</div>
            </NumberCard>
            
            <NumberCard>
              <div className="number-name">MobileAnk</div>
              <div className="number-value">{reportData.coreNumbers.mobileAnk}</div>
              <div className="calculation">{reportData.coreNumbers.mobileAnkCalculation}</div>
            </NumberCard>
          </div>
        </SectionContent>
      )}
    </Section>
  );

  const renderCompatibility = () => (
    <Section
      initial={{ opacity: 0, y: 20 }}
      animate={{ opacity: 1, y: 0 }}
      transition={{ duration: 0.6, delay: 0.1 }}
    >
      <SectionHeader onClick={() => toggleSection('compatibility')}>
        <h3>Section 2: Compatibility Analysis</h3>
        {expandedSections.has('compatibility') ? <FaChevronUp className="toggle-icon" /> : <FaChevronDown className="toggle-icon" />}
      </SectionHeader>
      
      {expandedSections.has('compatibility') && (
        <SectionContent
          initial={{ opacity: 0, height: 0 }}
          animate={{ opacity: 1, height: 'auto' }}
          transition={{ duration: 0.3 }}
        >
          <h4 style={{ color: '#FFD700', marginBottom: '1rem' }}>Name Compatibility</h4>
          <CompatibilityCard>
            <div className="compatibility-type">With Mulank</div>
            <div className="compatibility-status">{reportData.compatibilityAnalysis.nameCompatibility}</div>
          </CompatibilityCard>
          
          <CompatibilityCard>
            <div className="compatibility-type">With Bhagyank</div>
            <div className="compatibility-status">{reportData.compatibilityAnalysis.nameCompatibilityWithBhagyank}</div>
          </CompatibilityCard>
          
          {reportData.compatibilityAnalysis.nameSuggestions?.length > 0 && (
            <div style={{ marginTop: '1rem' }}>
              <h5 style={{ color: '#FFD700' }}>Name Suggestions:</h5>
              <ul style={{ color: 'white', marginLeft: '1rem' }}>
                {reportData.compatibilityAnalysis.nameSuggestions.map((suggestion, index) => (
                  <li key={index}>{suggestion}</li>
                ))}
              </ul>
            </div>
          )}
          
          <h4 style={{ color: '#FFD700', marginTop: '2rem', marginBottom: '1rem' }}>Mobile Number Compatibility</h4>
          <CompatibilityCard>
            <div className="compatibility-type">With Mulank</div>
            <div className="compatibility-status">{reportData.compatibilityAnalysis.mobileCompatibilityWithMulank}</div>
          </CompatibilityCard>
          
          <CompatibilityCard>
            <div className="compatibility-type">With Bhagyank</div>
            <div className="compatibility-status">{reportData.compatibilityAnalysis.mobileCompatibilityWithBhagyank}</div>
          </CompatibilityCard>
          
          {reportData.compatibilityAnalysis.mobileSuggestions?.length > 0 && (
            <div style={{ marginTop: '1rem' }}>
              <h5 style={{ color: '#FFD700' }}>Mobile Number Suggestions:</h5>
              <ul style={{ color: 'white', marginLeft: '1rem' }}>
                {reportData.compatibilityAnalysis.mobileSuggestions.map((suggestion, index) => (
                  <li key={index}>{suggestion}</li>
                ))}
              </ul>
            </div>
          )}
        </SectionContent>
      )}
    </Section>
  );

  const renderYogAnalysis = () => (
    <Section
      initial={{ opacity: 0, y: 20 }}
      animate={{ opacity: 1, y: 0 }}
      transition={{ duration: 0.6, delay: 0.2 }}
    >
      <SectionHeader onClick={() => toggleSection('yog')}>
        <h3>Section 3: Yog Analysis</h3>
        {expandedSections.has('yog') ? <FaChevronUp className="toggle-icon" /> : <FaChevronDown className="toggle-icon" />}
      </SectionHeader>
      
      {expandedSections.has('yog') && (
        <SectionContent
          initial={{ opacity: 0, height: 0 }}
          animate={{ opacity: 1, height: 'auto' }}
          transition={{ duration: 0.3 }}
        >
          {reportData.yogAnalysis.yogs?.length > 0 ? (
            <ul style={{ color: 'white', marginLeft: '1rem' }}>
              {reportData.yogAnalysis.yogs.map((yog, index) => (
                <li key={index} style={{ marginBottom: '0.5rem' }}>{yog}</li>
              ))}
            </ul>
          ) : (
            <p style={{ color: 'white' }}>No significant yog combinations found.</p>
          )}
        </SectionContent>
      )}
    </Section>
  );

  const renderPositionAnalysis = () => (
    <Section
      initial={{ opacity: 0, y: 20 }}
      animate={{ opacity: 1, y: 0 }}
      transition={{ duration: 0.6, delay: 0.3 }}
    >
      <SectionHeader onClick={() => toggleSection('position')}>
        <h3>Section 4: Position Analysis</h3>
        {expandedSections.has('position') ? <FaChevronUp className="toggle-icon" /> : <FaChevronDown className="toggle-icon" />}
      </SectionHeader>
      
      {expandedSections.has('position') && (
        <SectionContent
          initial={{ opacity: 0, height: 0 }}
          animate={{ opacity: 1, height: 'auto' }}
          transition={{ duration: 0.3 }}
        >
          <Table>
            <thead>
              <tr>
                <th>Position</th>
                <th>Digit</th>
                <th>Planetary Influence</th>
                <th>Life Area Effect</th>
              </tr>
            </thead>
            <tbody>
              {reportData.positionAnalysis.effects?.map((effect, index) => (
                <tr key={index}>
                  <td>{effect.position}</td>
                  <td>{effect.digit}</td>
                  <td>{effect.planetaryInfluence}</td>
                  <td>{effect.lifeAreaEffect}</td>
                </tr>
              ))}
            </tbody>
          </Table>
          <p style={{ color: 'rgba(255, 255, 255, 0.8)', fontStyle: 'italic', marginTop: '1rem' }}>
            Note: There is no Planetary Influence and Life Area Effect of '0' in numerology.
          </p>
        </SectionContent>
      )}
    </Section>
  );

  const renderHarmonyScore = () => (
    <Section
      initial={{ opacity: 0, y: 20 }}
      animate={{ opacity: 1, y: 0 }}
      transition={{ duration: 0.6, delay: 0.4 }}
    >
      <SectionHeader onClick={() => toggleSection('harmony')}>
        <h3>Section 7: Overall Harmony Score</h3>
        {expandedSections.has('harmony') ? <FaChevronUp className="toggle-icon" /> : <FaChevronDown className="toggle-icon" />}
      </SectionHeader>
      
      {expandedSections.has('harmony') && (
        <SectionContent
          initial={{ opacity: 0, height: 0 }}
          animate={{ opacity: 1, height: 'auto' }}
          transition={{ duration: 0.3 }}
        >
          <div style={{ textAlign: 'center', marginBottom: '2rem' }}>
            <div style={{ fontSize: '2rem', color: '#FFD700', fontWeight: 'bold', marginBottom: '0.5rem' }}>
              {reportData.harmonyScore.score}/{reportData.harmonyScore.maxScore} Stars
            </div>
            <div style={{ fontSize: '1.5rem', color: 'white', fontWeight: 'bold' }}>
              {reportData.harmonyScore.rating}
            </div>
          </div>
          
          {reportData.harmonyScore.score >= 4 ? (
            <p style={{ color: 'white', textAlign: 'center' }}>
              High harmony will help in achieving success, peace, and positive life outcomes.
            </p>
          ) : (
            <p style={{ color: 'white', textAlign: 'center' }}>
              To improve harmony: Focus on balancing your numbers through remedies and lifestyle changes.
            </p>
          )}
        </SectionContent>
      )}
    </Section>
  );

  return (
    <ReportContainer>
      <ReportHeader>
        <ReportTitle>Name & Mobile Correction Numerology Report</ReportTitle>
        <ClientInfo>
          <InfoGrid>
            <InfoItem>
              <div className="label">Full Name</div>
              <div className="value">{reportData.clientInfo.fullName}</div>
            </InfoItem>
            <InfoItem>
              <div className="label">Date of Birth</div>
              <div className="value">{reportData.clientInfo.dateOfBirth}</div>
            </InfoItem>
            {reportData.clientInfo.timeOfBirth && (
              <InfoItem>
                <div className="label">Time of Birth</div>
                <div className="value">{reportData.clientInfo.timeOfBirth}</div>
              </InfoItem>
            )}
            <InfoItem>
              <div className="label">Mobile Number</div>
              <div className="value">{reportData.clientInfo.mobileNumber}</div>
            </InfoItem>
            <InfoItem>
              <div className="label">Gender</div>
              <div className="value">{reportData.clientInfo.gender}</div>
            </InfoItem>
            <InfoItem>
              <div className="label">Report Date</div>
              <div className="value">{reportData.clientInfo.reportDate}</div>
            </InfoItem>
          </InfoGrid>
        </ClientInfo>
      </ReportHeader>

      {renderCoreNumbers()}
      {renderCompatibility()}
      {renderYogAnalysis()}
      {renderPositionAnalysis()}
      {renderHarmonyScore()}

      <ButtonGroup>
        <Button onClick={() => navigate('/generate')} className="secondary">
          <FaArrowLeft />
          Generate New Report
        </Button>
        <Button onClick={() => window.print()} className="primary">
          <FaDownload />
          Print Report
        </Button>
      </ButtonGroup>
    </ReportContainer>
  );
};

export default ReportViewer;