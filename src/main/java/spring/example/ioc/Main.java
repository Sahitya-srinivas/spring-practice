package spring.example.ioc;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;



public class Main {

	public static void main(String[] args) {

	// 	Using Spring IoC with XML Configuration
		ApplicationContext context = new ClassPathXmlApplicationContext("config/ioc-beans.xml");
		Sim sim = context.getBean("sim", Sim.class);
		sim.calling();
		sim.data();
		((ClassPathXmlApplicationContext) context).close();
		
		
	// 	Using Java-Based Configuration	
/*		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		Sim sim = context.getBean(Sim.class);
		sim.calling();
		sim.data();
		((AnnotationConfigApplicationContext) context).close();
*/		
	// Using Dependency Injector
/*		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		Mobile mobile = context.getBean(Mobile.class);
		mobile.useSim();
		((AnnotationConfigApplicationContext) context).close();
*/		
	}

}
