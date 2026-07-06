package com.jthread.sbcrudapp.advice;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.jthread.sbcrudapp.exception.StudentNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<Map<String,Object>> handleStudentNotFoundException(StudentNotFoundException e){
		Map<String,Object> response = new HashMap<String, Object>();
		response.put("status", HttpStatus.NOT_FOUND.value());
		response.put("message", e.getMessage());
		return new ResponseEntity<Map<String,Object>>(response,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleValidationException(
	        MethodArgumentNotValidException e) {

	    Map<String, Object> response = new HashMap<>();

	    response.put("status", HttpStatus.BAD_REQUEST.value());
	    response.put("message",
	            e.getBindingResult()
	             .getFieldError()
	             .getDefaultMessage());

	    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	
}
