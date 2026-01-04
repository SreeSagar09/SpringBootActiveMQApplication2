package com.app.service;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Service;

@Service
public class ActiveMQMessageConsumerServiceImpl implements ActiveMQMessageConsumerService {
	
	@JmsListener(destination = "demo-queue")
	@Override
	public void getMessage1(String message) {
		System.out.println(message+"[method-1]");
	}
	
	@JmsListener(destination = "demo-queue")
	@Override
	public void getMessage2(String message) {
		System.out.println(message+"[method-2]");
	}
	
	@JmsListener(destination = "demo-queue")
	@Override
	public void getMessage3(String message) {
		System.out.println(message+"[method-3]");
	}
}
