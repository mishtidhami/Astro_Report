import React, { useState } from 'react';
import { useForm } from 'react-hook-form';
import { useNavigate } from 'react-router-dom';
import styled from 'styled-components';
import { motion } from 'framer-motion';
import { toast } from 'react-toastify';
import axios from 'axios';
import { FaUser, FaCalendar, FaClock, FaPhone, FaVenusMars, FaSpinner, FaDownload, FaEye } from 'react-icons/fa';

const FormContainer = styled.div`
  max-width: 800px;
  margin: 0 auto;
  padding: 2rem;
`;

const FormCard = styled(motion.div)`
  background: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 20px;
  padding: 3rem;
  border: 1px solid rgba(255, 255, 255, 0.2);
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
`;

const FormTitle = styled.h2`
  color: #FFD700;
  font-size: 2.5rem;
  text-align: center;
  margin-bottom: 2rem;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.3);
`;

const FormSubtitle = styled.p`
  color: white;
  text-align: center;
  font-size: 1.1rem;
  margin-bottom: 3rem;
  line-height: 1.6;
`;

const FormGrid = styled.div`
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 2rem;
  margin-bottom: 2rem;
`;

const FormGroup = styled.div`
  display: flex;
  flex-direction: column;
`;

const Label = styled.label`
  color: #FFD700;
  font-weight: bold;
  margin-bottom: 0.5rem;
  font-size: 1.1rem;
  display: flex;
  align-items: center;
  gap: 0.5rem;
`;

const Input = styled.input`
  padding: 1rem;
  border: 2px solid rgba(255, 215, 0, 0.3);
  border-radius: 10px;
  font-size: 1rem;
  background: rgba(255, 255, 255, 0.1);
  color: white;
  transition: all 0.3s ease;
  
  &::placeholder {
    color: rgba(255, 255, 255, 0.7);
  }
  
  &:focus {
    outline: none;
    border-color: #FFD700;
    box-shadow: 0 0 10px rgba(255, 215, 0, 0.3);
  }
  
  &.error {
    border-color: #ff6b6b;
  }
`;

const Select = styled.select`
  padding: 1rem;
  border: 2px solid rgba(255, 215, 0, 0.3);
  border-radius: 10px;
  font-size: 1rem;
  background: rgba(255, 255, 255, 0.1);
  color: white;
  transition: all 0.3s ease;
  
  &:focus {
    outline: none;
    border-color: #FFD700;
    box-shadow: 0 0 10px rgba(255, 215, 0, 0.3);
  }
  
  option {
    background: #333;
    color: white;
  }
`;

const ErrorMessage = styled.span`
  color: #ff6b6b;
  font-size: 0.9rem;
  margin-top: 0.5rem;
`;

const ButtonGroup = styled.div`
  display: flex;
  gap: 1rem;
  justify-content: center;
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
  
  &:disabled {
    opacity: 0.6;
    cursor: not-allowed;
    transform: none !important;
  }
`;

const LoadingSpinner = styled.div`
  display: inline-block;
  animation: spin 1s linear infinite;
  
  @keyframes spin {
    0% { transform: rotate(0deg); }
    100% { transform: rotate(360deg); }
  }
`;

const InfoText = styled.p`
  color: rgba(255, 255, 255, 0.8);
  font-size: 0.9rem;
  margin-top: 0.5rem;
  font-style: italic;
`;

const NumerologyForm = () => {
  const [isLoading, setIsLoading] = useState(false);
  const [reportData, setReportData] = useState(null);
  const navigate = useNavigate();
  
  const {
    register,
    handleSubmit,
    formState: { errors },
    watch
  } = useForm();

  const onSubmit = async (data) => {
    setIsLoading(true);
    try {
      const response = await axios.post('/api/numerology/generate-report', data);
      setReportData(response.data);
      toast.success('Report generated successfully!');
    } catch (error) {
      console.error('Error generating report:', error);
      toast.error('Error generating report. Please try again.');
    } finally {
      setIsLoading(false);
    }
  };

  const downloadPDF = async (data) => {
    setIsLoading(true);
    try {
      const response = await axios.post('/api/numerology/generate-pdf', data, {
        responseType: 'blob'
      });
      
      const url = window.URL.createObjectURL(new Blob([response.data]));
      const link = document.createElement('a');
      link.href = url;
      link.setAttribute('download', 'numerology-report.pdf');
      document.body.appendChild(link);
      link.click();
      link.remove();
      
      toast.success('PDF downloaded successfully!');
    } catch (error) {
      console.error('Error downloading PDF:', error);
      toast.error('Error downloading PDF. Please try again.');
    } finally {
      setIsLoading(false);
    }
  };

  const handleViewReport = () => {
    if (reportData) {
      navigate('/report', { state: { reportData } });
    }
  };

  return (
    <FormContainer>
      <FormCard
        initial={{ opacity: 0, y: 50 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.8 }}
      >
        <FormTitle>Generate Your Numerology Report</FormTitle>
        <FormSubtitle>
          Enter your details below to receive a comprehensive Name & Mobile Correction Numerology Report
        </FormSubtitle>

        <form onSubmit={handleSubmit(onSubmit)}>
          <FormGrid>
            <FormGroup>
              <Label>
                <FaUser />
                Full Name
              </Label>
              <Input
                type="text"
                placeholder="Enter your full name as on official documents"
                {...register('fullName', {
                  required: 'Full name is required',
                  pattern: {
                    value: /^[a-zA-Z\s]+$/,
                    message: 'Name should contain only letters and spaces'
                  }
                })}
                className={errors.fullName ? 'error' : ''}
              />
              {errors.fullName && <ErrorMessage>{errors.fullName.message}</ErrorMessage>}
              <InfoText>Enter your complete name as it appears on official documents</InfoText>
            </FormGroup>

            <FormGroup>
              <Label>
                <FaCalendar />
                Date of Birth
              </Label>
              <Input
                type="text"
                placeholder="DD-MM-YYYY (e.g., 15-03-1990)"
                {...register('dateOfBirth', {
                  required: 'Date of birth is required',
                  pattern: {
                    value: /^(0[1-9]|[12][0-9]|3[01])-(0[1-9]|1[012])-(19|20)\d\d$/,
                    message: 'Please enter date in DD-MM-YYYY format'
                  }
                })}
                className={errors.dateOfBirth ? 'error' : ''}
              />
              {errors.dateOfBirth && <ErrorMessage>{errors.dateOfBirth.message}</ErrorMessage>}
              <InfoText>Format: DD-MM-YYYY (e.g., 15-03-1990)</InfoText>
            </FormGroup>

            <FormGroup>
              <Label>
                <FaClock />
                Time of Birth (Optional)
              </Label>
              <Input
                type="text"
                placeholder="HH:MM (24-hour format, e.g., 14:30)"
                {...register('timeOfBirth', {
                  pattern: {
                    value: /^([01]?[0-9]|2[0-3]):[0-5][0-9]$/,
                    message: 'Please enter time in HH:MM format (24-hour)'
                  }
                })}
                className={errors.timeOfBirth ? 'error' : ''}
              />
              {errors.timeOfBirth && <ErrorMessage>{errors.timeOfBirth.message}</ErrorMessage>}
              <InfoText>Optional: Enter in 24-hour format (e.g., 14:30)</InfoText>
            </FormGroup>

            <FormGroup>
              <Label>
                <FaPhone />
                Mobile Number
              </Label>
              <Input
                type="text"
                placeholder="10-digit mobile number (e.g., 9876543210)"
                {...register('mobileNumber', {
                  required: 'Mobile number is required',
                  pattern: {
                    value: /^[6-9]\d{9}$/,
                    message: 'Mobile number must be 10 digits starting with 6-9'
                  }
                })}
                className={errors.mobileNumber ? 'error' : ''}
              />
              {errors.mobileNumber && <ErrorMessage>{errors.mobileNumber.message}</ErrorMessage>}
              <InfoText>10-digit number starting with 6, 7, 8, or 9</InfoText>
            </FormGroup>

            <FormGroup>
              <Label>
                <FaVenusMars />
                Gender
              </Label>
              <Select
                {...register('gender', {
                  required: 'Gender is required'
                })}
                className={errors.gender ? 'error' : ''}
              >
                <option value="">Select Gender</option>
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option value="Other">Other</option>
              </Select>
              {errors.gender && <ErrorMessage>{errors.gender.message}</ErrorMessage>}
              <InfoText>Select your gender for personalized analysis</InfoText>
            </FormGroup>
          </FormGrid>

          <ButtonGroup>
            <Button
              type="submit"
              className="primary"
              disabled={isLoading}
              whileHover={{ scale: 1.05 }}
              whileTap={{ scale: 0.95 }}
            >
              {isLoading ? (
                <>
                  <LoadingSpinner>
                    <FaSpinner />
                  </LoadingSpinner>
                  Generating Report...
                </>
              ) : (
                <>
                  <FaEye />
                  Generate Report
                </>
              )}
            </Button>

            {reportData && (
              <>
                <Button
                  type="button"
                  className="secondary"
                  onClick={() => downloadPDF(watch())}
                  disabled={isLoading}
                  whileHover={{ scale: 1.05 }}
                  whileTap={{ scale: 0.95 }}
                >
                  {isLoading ? (
                    <>
                      <LoadingSpinner>
                        <FaSpinner />
                      </LoadingSpinner>
                      Downloading...
                    </>
                  ) : (
                    <>
                      <FaDownload />
                      Download PDF
                    </>
                  )}
                </Button>

                <Button
                  type="button"
                  className="secondary"
                  onClick={handleViewReport}
                  whileHover={{ scale: 1.05 }}
                  whileTap={{ scale: 0.95 }}
                >
                  <FaEye />
                  View Report
                </Button>
              </>
            )}
          </ButtonGroup>
        </form>
      </FormCard>
    </FormContainer>
  );
};

export default NumerologyForm;