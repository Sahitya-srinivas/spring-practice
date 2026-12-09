package com.springConfig;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import spring.ioc.Airtel;
import spring.ioc.Sim;


@Configuration
@ComponentScan("com.spring")
public class AppConfig {

	// Using Java based Annotation
	@Bean
	public Sim sim() {
		return new Airtel();
	}
 
	
}
