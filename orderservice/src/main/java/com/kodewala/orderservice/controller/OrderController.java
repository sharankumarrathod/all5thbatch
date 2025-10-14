package com.kodewala.orderservice.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

	@GetMapping("/order")
	public ResponseEntity<Map<String, Object>> placeOrder() {
		
		Map<String, Object> error = new HashMap<>();
		error.put("timestamp", LocalDateTime.now());
		error.put("status", HttpStatus.OK.value());
		error.put("message", "Order has been placed...");
		return new ResponseEntity<>(error, HttpStatus.OK);

	}
}
