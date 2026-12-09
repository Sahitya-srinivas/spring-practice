package spring.application.context;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("spring.application.context")
public class AppConfig {
	
	@Bean
	public Employee employee() {
		return new Employee("Priya",26);
	}

}
