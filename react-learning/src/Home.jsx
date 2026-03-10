// Import React hooks
import { useState } from "react";
// Import CSS file
import "./Home.css";
import Display from "./Display";

export default function Home() {

  // State to control Add Contact popup visibility
  const [showAddPopup, setShowAddPopup] = useState(false);

const [refreshTrigger, setRefreshTrigger] = useState(0);
//   // This state will store all contacts received from backend
// const [contacts, setContacts] = useState([]);

  // State to store form data for new contact
  const [contactData, setContactData] = useState({
    contactname: "",
    contactno: "",
    sync: false
  });

  // State to store search input value
  const [search, setSearch] = useState("");


  // This function runs when user types inside inputs
  const handleChange = (e) => {

    // Extract name, value, type and checked from event
    const { name, value, type, checked } = e.target;

    // Update state dynamically
    setContactData({
      ...contactData,                      // keep previous values
      [name]: type === "checkbox" ? checked : value  // handle checkbox separately
    });
  };


  // This function calls backend to add contact
const handleAddContact = async () => {

  try {
    const response = await fetch("http://localhost:8103/api/contacts", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      credentials: "include",   // 🔥 THIS IS THE KEY
      body: JSON.stringify(contactData)
    });

    if (response.ok) {
      alert("Contact Added Successfully!");
      setShowAddPopup(false);
      setRefreshTrigger(prev => prev + 1); // trigger display refresh
    } else {
      alert("Unauthorized or failed");
    }

  } catch (error) {
    console.error(error);
    alert("Backend not reachable");
  }
};



  // This function calls backend to recover all contacts
  const handleRecoverAll = async () => {

    try {

      const response = await fetch(
      "http://localhost:8103/api/recover",
      {
        method: "POST",      // match your backend
        credentials: "include"
      }
    );

      if (response.ok) {
        alert("Recovered all contacts!");
        setRefreshTrigger(prev => prev + 1);
      } else {
        alert("Recover failed");
      }

    } catch (error) {
      console.error(error);
      alert("Backend not reachable");
    }
  };


  return (
    <div className="home-container">

      {/* ---------------- NAVIGATION BAR ---------------- */}
      <div className="navbar">

        {/* Contact icon */}
        <div className="logo">
          📇
        </div>

        {/* Search input */}
        <input
          type="text"
          placeholder="Search contacts..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />

        {/* Buttons */}
        <div className="nav-buttons">

          {/* Add button */}
          <button onClick={() => setShowAddPopup(true)}>
            ➕
          </button>

          {/* Recover All button */}
          <button onClick={handleRecoverAll}>
            Recover All
          </button>

        </div>

      </div>
      <Display refreshTrigger={refreshTrigger} />


      {/* ---------------- ADD CONTACT POPUP ---------------- */}
      {showAddPopup && (
        <div className="modal">

          <div className="modal-content">

            <h2>Add Contact</h2>

            {/* Contact Name */}
            <input
              type="text"
              name="contactname"
              placeholder="Contact Name"
              onChange={handleChange}
            />

            {/* Contact Number */}
            <input
              type="text"
              name="contactno"
              placeholder="Contact Number"
              onChange={handleChange}
            />

            {/* Sync Toggle */}
            <label>
              <input
                type="checkbox"
                name="sync"
                onChange={handleChange}
              />
              Sync
            </label>

            {/* Submit button */}
            <button onClick={handleAddContact}>
              Add Contact
            </button>

            {/* Cancel button */}
            <button onClick={() => setShowAddPopup(false)}>
              Cancel
            </button>

          </div>
        </div>
      )}

    </div>
  );
}