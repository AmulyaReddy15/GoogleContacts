import { useState, useEffect } from "react";
import "./Display.css";

export default function Display({ refreshTrigger }) {

  // Store contacts from backend
  const [contacts, setContacts] = useState([]);

  // Track expanded contact
  const [expandedId, setExpandedId] = useState(null);

  // ---------------- DISPLAY FUNCTION ----------------
  const display = async () => {

    try {

      const response = await fetch(
        "http://localhost:8103/api/contacts",
        {
          credentials: "include"
        }
      );

      if (response.ok) {

        const data = await response.json();

        setContacts(data);

      }

    } catch (error) {
      console.error(error);
    }
  };

  // Run when component loads
  useEffect(() => {
    display();
  }, []);

  // Run when refreshTrigger changes (after add)
  useEffect(() => {
    display();
  }, [refreshTrigger]);


  // ---------------- DELETE FUNCTION ----------------
  const deleteContact = async (id) => {

    try {

      const response = await fetch(
        `http://localhost:8103/api/contact/${id}`,
        {
          method: "DELETE",
          credentials: "include"
        }
      );

      if (response.ok) {

        alert("Deleted successfully");

        display();  // refresh list after delete

      } else {
        alert("Delete failed");
      }

    } catch (error) {
      console.error(error);
    }
  };


  return (

    <div className="contact-list">

      {contacts.map((contact) => (

        <div
          key={contact.contactid}
          className="contact-card"
          onClick={() =>
            setExpandedId(
              expandedId === contact.contactid
                ? null
                : contact.contactid
            )
          }
        >

          <h3>{contact.contactname}</h3>
          <p>{contact.contactno}</p>

          {expandedId === contact.contactid && (

            <div className="contact-actions">

              <button
                onClick={(e) => {
                  e.stopPropagation();
                  deleteContact(contact.contactid);
                }}
              >
                Delete
              </button>

              <button
                onClick={(e) => e.stopPropagation()}
              >
                Edit
              </button>

            </div>
          )}

        </div>
      ))}

    </div>
  );
}