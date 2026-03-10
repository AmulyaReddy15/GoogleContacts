package com.example.firstUsecase.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.example.firstUsecase.exception.ErrorResponse;

public class GlobalExceptionHandler {
	
	@ExceptionHandler(ContactNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleContactNotFound(ContactNotFoundException ex) {

	    ErrorResponse error = new ErrorResponse(
	        ex.getMessage(),
	        404,
	        LocalDateTime.now()
	    );

	    return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}


}
