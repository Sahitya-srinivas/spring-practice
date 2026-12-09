package spring.beanLifeCycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("config/bean-lifecycle.xml");
		context.getBean(XMLBean.class).execute();
		context.getBean(InterfaceBean.class).execute();
		context.getBean(AnnotationBean.class).execute();
		System.out.println("***ApplicationContext is about to close***");
		((ClassPathXmlApplicationContext) context).close();
		System.out.print("***ApplicationContext is closed***");
	}

}
