package com.app.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.service.ActiveMQMessageProducerService;

@RestController
@RequestMapping(path = "/app")
public class AppController {
	
	@Autowired
	private ActiveMQMessageProducerService activeMQMessageProducerService;
	
	@PostMapping(path = "/sendMessage")
	public ResponseEntity<Map<String, Object>> sendMessage(@RequestBody String message){
		
		ResponseEntity<Map<String, Object>> responseEntity = null;
		try {
			activeMQMessageProducerService.sendMessage(message);
			responseEntity = new ResponseEntity<>(Map.of("description", "send successfully"), HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			responseEntity = new ResponseEntity<>(Map.of("description", e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}
}
