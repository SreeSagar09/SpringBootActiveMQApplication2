package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class ActiveMQMessageProducerServiceImpl implements ActiveMQMessageProducerService {
	
	@Autowired
	private JmsTemplate jmsTemplate;

	@Override
	public void sendMessage(String message) {
		jmsTemplate.convertAndSend("demo-queue", message);
	}
}
