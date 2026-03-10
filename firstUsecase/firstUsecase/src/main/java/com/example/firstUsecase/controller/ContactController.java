package com.example.firstUsecase.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.firstUsecase.dto.ContactRequest;
import com.example.firstUsecase.dto.LoginRequest;
import com.example.firstUsecase.dto.RegisterRequest;
import com.example.firstUsecase.model.ActiveContacts;
import com.example.firstUsecase.model.User;
import com.example.firstUsecase.service.ServiceContatc;

import jakarta.servlet.http.HttpSession;

@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RestController
@RequestMapping("/api")
public class ContactController {

    @Autowired
    private ServiceContatc service;
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        return service.register(request);
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest log, HttpSession session) {

     return service.login(log, session);
    }
    
    @PostMapping("/contacts")
    public ResponseEntity<?> saveContact(@RequestBody ContactRequest conrequest,HttpSession session) {
    	User existingUser =
                (User) session.getAttribute("user");

        if (existingUser == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Please login first");
        }

        return service.addContact(conrequest, existingUser);
    }

    
    @DeleteMapping("/contact/{contactId}")
    public ResponseEntity<?> deleteContact(@PathVariable Integer contactId, HttpSession session) {

        return service.deleteContact(contactId, session);
    }
    
    
    @PostMapping("/recover")
    public ResponseEntity<?> recover(HttpSession session) {
    	User existingUser = (User) session.getAttribute("user");

        if (existingUser == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Please login first");
        }
    	return service.recover(existingUser);
    }
    
    @GetMapping("/contacts")  // GET request for displaying contacts
    public ResponseEntity<?> displayContacts(HttpSession session) {

        // Get logged-in user from session
        User existingUser = (User) session.getAttribute("user");

        // If no user in session → unauthorized
        if (existingUser == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Please login first");
        }

        // Call service layer to get contacts
     // Now this returns DTO list
        return ResponseEntity.ok(
                service.getContactsByUser(existingUser)
        );
    }
}



