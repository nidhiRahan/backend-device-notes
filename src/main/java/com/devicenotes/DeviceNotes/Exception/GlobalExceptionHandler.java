package com.devicenotes.DeviceNotes.Exception;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
	
	@ExceptionHandler(BadRequestException.class) 
	public ResponseEntity<Map<String, String>> handleBadRequest(BadRequestException ex) {
		log.warn("Validation failure: {}", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST) .body(Map.of("error", ex.getMessage())); 
		} 
	
	@ExceptionHandler(Exception.class) 
	public ResponseEntity<Map<String, String>> handleGeneric(Exception ex) { 
			// Avoid leaking internals; keep consumer-friendly
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR) .body(Map.of("error", "Unexpected error"));
			}
	
}
