import { useState } from "react";
import { BrowserRouter as Router, Routes, Route, useNavigate } from "react-router-dom";
import "./App.css";
import Home from "./Home";
import Register from "./Register";
import Login from "./Login";


// Separate component for Landing Page
function LandingPage() {

  const [showRegister, setShowRegister] = useState(false);
  const [showLogin, setShowLogin] = useState(false);

  const navigate = useNavigate();

  const handleLoginSuccess = () => {
    setShowLogin(false);
    navigate("/home");
  };

  return (
    <div className="container">

      <h1>Google Contacts</h1>
      <p>Welcome to your personal contact management system.</p>

      <div className="button-group">

        {/* When clicked → set showRegister true */}
        <button onClick={() => setShowRegister(true)}>
          Register
        </button>

        {/* When clicked → set showLogin true */}
        <button onClick={() => setShowLogin(true)}>
          Login
        </button>

      </div>

      {/* If showRegister is true → render Register component */}
      {showRegister && (
        <Register
          close={() => setShowRegister(false)}
          goToLogin={() => {
            setShowRegister(false);
            setShowLogin(true);
          }}
        />
      )}

      {/* If showLogin is true → render Login component */}
      {showLogin && (
        <Login
          close={() => setShowLogin(false)}
          loginSuccess={handleLoginSuccess}
        />
      )}

    </div>
  );
}


// MAIN APP COMPONENT
export default function App() {
  return (
    <Router>
      <Routes>

        {/* "/" loads LandingPage */}
        <Route path="/" element={<LandingPage />} />

        {/* "/home" loads Home.jsx */}
        <Route path="/home" element={<Home />} />

      </Routes>
    </Router>
  );
}