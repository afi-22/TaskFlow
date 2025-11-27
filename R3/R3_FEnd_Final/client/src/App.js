import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Login from './components/Login';
import Workspace from './components/Workspace';
import Registration from './components/Registration';
import ForgotPassword from './components/ForgotPassword';

function App() {
  return (
    <Router>
      <Routes>
        {/* Route for the Login page */}
        <Route path="/" element={<Login />} />
        <Route path="/login" element={<Login />} />

        {/* Route for the Workspace page */}
        <Route path="/workspace" element={<Workspace />} />

        {/* Route for the Registration page */}
        <Route path="/registration" element={<Registration />} />

        {/* Add any other routes as needed */}
        <Route path="/forgot" element={<ForgotPassword />} />
      </Routes>
    </Router>
  );
}

export default App;
