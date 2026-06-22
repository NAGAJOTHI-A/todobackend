package com.example.jsp.todoapp.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class globalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> handleRuntimeException(
			MethodArgumentNotValidException ex)
	{
		Map<String,String> errors=new HashMap<>();
		for(FieldError fieldError:ex.getBindingResult().getFieldErrors()) {
			errors.put( fieldError.getField(), fieldError.getDefaultMessage());
		}
		return ResponseEntity.badRequest().body(errors);
	}
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<Map<String,String>> handleRuntimeException(RuntimeException ex)
	{
		return ResponseEntity.
				status(HttpStatus.NOT_FOUND).
				body(Map.of("error",ex.getMessage()));
	}
}
