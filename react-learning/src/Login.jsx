import { useState } from "react";
import "./Login.css";

export default function Login({ close, loginSuccess }) {

  // Store login data
  const [formData, setFormData] = useState({
    username: "",
    password: ""
  });


  // Handle typing
  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };


  // Call backend login API
  const handleLogin = async () => {

  try {

    const response = await fetch("http://localhost:8103/api/login", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      credentials: "include",   // 🔥 ADD THIS
      body: JSON.stringify(formData)
    });

    const message = await response.text();

    if (response.ok) {
      alert(message);
      loginSuccess();
    } else {
      alert("Login failed: " + message);
    }

  } catch (error) {
    console.error(error);
    alert("Backend not reachable");
  }
};

  return (
    <div className="modal">
      <div className="modal-content">

        <h2>Login</h2>

        <input
          type="text"
          name="username"
          placeholder="Username"
          onChange={handleChange}
        />

        <input
          type="password"
          name="password"
          placeholder="Password"
          onChange={handleChange}
        />

        <button onClick={handleLogin}>Login</button>
        <button onClick={close}>Cancel</button>

      </div>
    </div>
  );
}