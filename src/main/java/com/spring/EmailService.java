package com.spring;

import org.springframework.stereotype.Component;



@Component
public class EmailService implements MessageService {

	@Override
	public void sendMessage() {
		System.out.println("Email Sent successfully");
	}
	
	public void subscribe() {
		System.out.println("You have subscribed to the channel");
	}

}
