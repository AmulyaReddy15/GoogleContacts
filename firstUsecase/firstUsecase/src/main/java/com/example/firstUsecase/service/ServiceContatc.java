package com.example.firstUsecase.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.firstUsecase.dto.ContactRequest;
import com.example.firstUsecase.dto.ContactResponse;
import com.example.firstUsecase.dto.LoginRequest;
import com.example.firstUsecase.dto.RegisterRequest;
import com.example.firstUsecase.exception.ContactNotFoundException;
import com.example.firstUsecase.exception.InvalidCredentialsException;
import com.example.firstUsecase.exception.UnauthorizedException;
import com.example.firstUsecase.exception.UserNotFoundException;
import com.example.firstUsecase.model.ActiveContacts;
import com.example.firstUsecase.model.DeletedContacts;
import com.example.firstUsecase.model.User;
import com.example.firstUsecase.repository.ContactRepo;
import com.example.firstUsecase.repository.DeleteRepo;
import com.example.firstUsecase.repository.UserRepo;

import jakarta.servlet.http.HttpSession;

@Service
public class ServiceContatc {
	private UserRepo userrepo;
	private ContactRepo conrepo;
	private DeleteRepo delrepo;

	@Autowired
    public ServiceContatc(UserRepo userrepo,
            ContactRepo conrepo,
            DeleteRepo delrepo) {
            this.userrepo = userrepo;
            this.conrepo = conrepo;
            this.delrepo = delrepo;
        }

	
	public ResponseEntity<?> register(RegisterRequest request) {
    	User user = new User();
    	user.setUsername(request.getUsername());
    	user.setEmail(request.getEmail());
    	user.setPassword((request.getPassword()));
    	
    	userrepo.save(user);
    	
    	return ResponseEntity.status(HttpStatus.CREATED)
                .body("Registered Successfully");
    }
    
	public ResponseEntity<?> login(LoginRequest log, HttpSession session) {
		User existingUser = userrepo
				.findByUsername(log.getUsername())
				.orElse(null);
		if (existingUser == null) {
	        return ResponseEntity
	                .status(HttpStatus.NOT_FOUND)
	                .body("User not found");
	    }
		
		// Compare plain passwords directly
		if (!log.getPassword().equals(existingUser.getPassword())) {

		    return ResponseEntity
		            .status(HttpStatus.UNAUTHORIZED)
		            .body("Invalid password");
		}

		// Store user in session
		session.setAttribute("user", existingUser);

		return ResponseEntity.ok("Login successful");
	}
	    
	// adding contacts    
    public ResponseEntity<?> addContact(ContactRequest conrequest, User existingUser) {
    	ActiveContacts contact = new ActiveContacts();
    	contact.setContactname(conrequest.getContactname());
    	contact.setContactno(conrequest.getContactno());
    	contact.setSync(conrequest.isSync());
    	 contact.setUser(existingUser);


    	 conrepo.save(contact);

    	 
    	 return ResponseEntity
    	            .status(HttpStatus.CREATED)
    	            .body("Contact added successfully");
    }
    
    //deleting contacts
    
    @Transactional
    public  ResponseEntity<?> deleteContact(Integer contactid, HttpSession session) {
    	// check login
    	User existingUser =
                (User) session.getAttribute("user");

        if (existingUser == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Please login first");
        }
        //getting contact from db
    	ActiveContacts contact = conrepo.findById(contactid)
    			.orElse(null);
        if (contact == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Contact not found");
        }
        System.out.println("Session User ID: " + existingUser.getUserid());
        System.out.println("Contact Owner ID: " + contact.getUser().getUserid());

    	//check userid from session and contact table
    	if (!contact.getUser().getUserid().equals(existingUser.getUserid())) {
    		return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body("You cannot delete this contact");
    	}

    	if(contact.isSync()) {
    		 DeletedContacts deleted = new DeletedContacts();
    		 deleted.setUser(contact.getUser());
    		 deleted.setContactname(contact.getContactname());
    		 deleted.setContactno(contact.getContactno());
    		 
    		 delrepo.save(deleted);
    	}
    	
    	conrepo.delete(contact);
    	return ResponseEntity
                .ok("Contact deleted successfully");
    }
    
    @Transactional
    public ResponseEntity<?> recover(User existingUser) {
    	
    	List<DeletedContacts> deletedList = delrepo.findAllByUser(existingUser);
    	
        if (deletedList.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No deleted contacts to recover");
        }
        
    	for (DeletedContacts deleted : deletedList) {
    		ActiveContacts cons = new ActiveContacts();
    		cons.setUser(deleted.getUser());
    		cons.setContactname(deleted.getContactname());
    		cons.setContactno(deleted.getContactno());
    		cons.setSync(true);
    		
    		conrepo.save(cons);
    	}
    	
    	delrepo.deleteAll(deletedList);
    	
    	return ResponseEntity.ok("Recovered successfully");
    	
    }
    // Method to get contacts by user
    public List<ContactResponse> getContactsByUser(User user) {

        // Get all contacts of logged-in user
        List<ActiveContacts> contacts =
                conrepo.findByUser(user);

        // Convert entity → DTO
        return contacts.stream()
                .map(contact -> new ContactResponse(
                        contact.getContactid(),
                        contact.getContactname(),
                        contact.getContactno(),
                        contact.isSync()
                ))
                .toList();
    }
}
