import { useState } from "react";
import "./Register.css";

export default function Register({ close, goToLogin }) {

  // State to store form data
  const [formData, setFormData] = useState({
    username: "",
    email: "",
    password: ""
  });


  // Update state when user types
  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };


  // Call backend register API
  const handleRegister = async () => {

    try {

      const response = await fetch("http://localhost:8103/api/register", {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify(formData)
      });

      if (response.ok) {
        alert("Registered successfully!");
        goToLogin(); // After register → go to login popup
      } else {
        alert("Registration failed");
      }

    } catch (error) {
      console.error("Error:", error);
      alert("Backend not reachable");
    }
  };


  return (
    <div className="modal">
      <div className="modal-content">

        <h2>Register</h2>

        <input
          type="text"
          name="username"
          placeholder="Username"
          onChange={handleChange}
        />

        <input
          type="email"
          name="email"
          placeholder="Email"
          onChange={handleChange}
        />

        <input
          type="password"
          name="password"
          placeholder="Password"
          onChange={handleChange}
        />

        <button onClick={handleRegister}>Register</button>
        <button onClick={close}>Cancel</button>

      </div>
    </div>
  );
}