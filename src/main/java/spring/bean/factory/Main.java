package spring.bean.factory;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {

		BeanFactory factory = new ClassPathXmlApplicationContext("config/bean-factory-demo.xml");
		
	    Student student1 = (Student) factory.getBean("student1");
	    System.out.println(student1);
	    
	    Student student2 = (Student) factory.getBean("student2");
	    System.out.println(student2);
	    
		((ClassPathXmlApplicationContext) factory).close();
		
	}

}
