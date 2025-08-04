import React from 'react';
import { Link, useLocation } from 'react-router-dom';
import styled from 'styled-components';
import { FaStar, FaUser, FaFileAlt } from 'react-icons/fa';

const HeaderContainer = styled.header`
  background: linear-gradient(135deg, #228B22 0%, #32CD32 100%);
  padding: 1rem 2rem;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
`;

const Nav = styled.nav`
  display: flex;
  justify-content: space-between;
  align-items: center;
  max-width: 1200px;
  margin: 0 auto;
`;

const Logo = styled.div`
  display: flex;
  align-items: center;
  gap: 0.5rem;
  
  h1 {
    color: #FFD700;
    font-size: 1.8rem;
    font-weight: bold;
    margin: 0;
  }
  
  .logo-icon {
    color: #FFD700;
    font-size: 2rem;
  }
`;

const NavLinks = styled.div`
  display: flex;
  gap: 2rem;
  align-items: center;
`;

const NavLink = styled(Link)`
  color: white;
  text-decoration: none;
  font-weight: 500;
  padding: 0.5rem 1rem;
  border-radius: 5px;
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  gap: 0.5rem;
  
  &:hover {
    background: rgba(255, 255, 255, 0.1);
    color: #FFD700;
  }
  
  &.active {
    background: rgba(255, 215, 0, 0.2);
    color: #FFD700;
  }
`;

const TrustedBy = styled.div`
  color: #FFD700;
  font-size: 0.9rem;
  font-weight: 500;
`;

const Header = () => {
  const location = useLocation();

  return (
    <HeaderContainer>
      <Nav>
        <Logo>
          <FaStar className="logo-icon" />
          <h1>ASTROLEARN</h1>
        </Logo>
        
        <NavLinks>
          <NavLink 
            to="/" 
            className={location.pathname === '/' ? 'active' : ''}
          >
            <FaStar />
            Home
          </NavLink>
          <NavLink 
            to="/generate" 
            className={location.pathname === '/generate' ? 'active' : ''}
          >
            <FaUser />
            Generate Report
          </NavLink>
          <NavLink 
            to="/report" 
            className={location.pathname === '/report' ? 'active' : ''}
          >
            <FaFileAlt />
            View Report
          </NavLink>
        </NavLinks>
        
        <TrustedBy>
          Trusted by 1.75+ million people
        </TrustedBy>
      </Nav>
    </HeaderContainer>
  );
};

export default Header;