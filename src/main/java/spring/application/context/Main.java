package spring.application.context;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class Main {

	public static void main(String[] args) {

		// 1. Using AnnotationConfigApplicationContext
		ApplicationContext context1 = new AnnotationConfigApplicationContext(AppConfig.class);
		Employee employee = context1.getBean(Employee.class);
		System.out.println(employee);
		((AnnotationConfigApplicationContext) context1).close();
		
		
		// 2. Using FileSystemXmlApplicationContext
		String path = "src/main/resources/config/employee-bean.xml";
		ApplicationContext context2 = new FileSystemXmlApplicationContext(path);
		Employee employee1 = context2.getBean("employee1",Employee.class);
		System.out.println(employee1);
		((FileSystemXmlApplicationContext) context2).close();
		
		
		// 3. Using ClassPathXmlApplicationContext
		ApplicationContext context3 = new ClassPathXmlApplicationContext("/config/employee-bean.xml");
		Employee employee2 = (Employee) context3.getBean("employee2");
		System.out.println(employee2);
		((ClassPathXmlApplicationContext) context3).close();
		
	}

}
