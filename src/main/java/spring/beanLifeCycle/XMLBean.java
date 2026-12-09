package spring.beanLifeCycle;

public class XMLBean {

	public void init() {
		System.out.println("XML bean initialized");
	}
	
	public void execute() {
		System.out.println("XML bean is ready for use");
	}
	
	public void destroy() {
		System.out.println("XML bean destroyed");
	}
}
