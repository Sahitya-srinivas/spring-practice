package spring.dependency.injector;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("config/dependecy-injector.xml");
		
		// 1. Using Constructor Dependency Injection		
		Vehicle vehicle = (Vehicle) context.getBean("vehicleConstructorDI");
		vehicle.run();
		
		// 2. Using Setter Dependency Injection
		Vehicle vehicle2 = (Vehicle) context.getBean("vehicleSetterDI");
		vehicle2.run();
		
		((ClassPathXmlApplicationContext) context).close();
	}

}
