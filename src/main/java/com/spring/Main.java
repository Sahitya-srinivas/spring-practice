package com.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.config.AppConfig;


public class Main {

	public static void main(String[] args) {

		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		NotificationService service = context.getBean(NotificationService.class);
		service.notifyUser();
		((AnnotationConfigApplicationContext) context).close();
	}

}
