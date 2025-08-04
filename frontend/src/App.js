import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import { ToastContainer } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';
import styled, { createGlobalStyle } from 'styled-components';
import Header from './components/Header';
import NumerologyForm from './components/NumerologyForm';
import ReportViewer from './components/ReportViewer';
import Home from './components/Home';

const GlobalStyle = createGlobalStyle`
  * {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
  }

  body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    min-height: 100vh;
    color: #333;
  }

  .spiritual-gradient {
    background: linear-gradient(135deg, #228B22 0%, #32CD32 50%, #FFD700 100%);
  }

  .golden-text {
    color: #FFD700;
  }

  .spiritual-green {
    color: #228B22;
  }

  .white-text {
    color: #FFFFFF;
  }

  .grey-text {
    color: #808080;
  }
`;

const AppContainer = styled.div`
  min-height: 100vh;
  display: flex;
  flex-direction: column;
`;

const MainContent = styled.main`
  flex: 1;
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
  width: 100%;
`;

function App() {
  return (
    <Router>
      <GlobalStyle />
      <AppContainer>
        <Header />
        <MainContent>
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/generate" element={<NumerologyForm />} />
            <Route path="/report" element={<ReportViewer />} />
          </Routes>
        </MainContent>
        <ToastContainer
          position="top-right"
          autoClose={5000}
          hideProgressBar={false}
          newestOnTop={false}
          closeOnClick
          rtl={false}
          pauseOnFocusLoss
          draggable
          pauseOnHover
          theme="light"
        />
      </AppContainer>
    </Router>
  );
}

export default App;