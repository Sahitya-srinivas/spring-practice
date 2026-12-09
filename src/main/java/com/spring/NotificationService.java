package com.spring;

import org.springframework.stereotype.Component;

@Component
public class NotificationService {

    private final EmailService emailService;
	
	public final MessageService messageService;
	
	public NotificationService(MessageService messageService, EmailService emailService) {
		this.messageService = messageService;
		this.emailService = emailService;
	}

	public void notifyUser() {
		messageService.sendMessage();
		emailService.subscribe();
	}
	
}
