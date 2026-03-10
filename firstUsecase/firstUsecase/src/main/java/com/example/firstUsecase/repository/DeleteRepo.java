package com.example.firstUsecase.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.firstUsecase.model.DeletedContacts;
import com.example.firstUsecase.model.User;

public interface DeleteRepo extends JpaRepository<DeletedContacts, Integer> {

    List<DeletedContacts> findAllByUser(User user);


}
