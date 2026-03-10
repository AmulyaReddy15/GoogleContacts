package com.example.firstUsecase.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.firstUsecase.model.ActiveContacts;
import com.example.firstUsecase.model.User;

public interface ContactRepo extends JpaRepository<ActiveContacts, Integer> {
	 // Spring automatically generates query
    List<ActiveContacts> findByUser(User user);
	

}
