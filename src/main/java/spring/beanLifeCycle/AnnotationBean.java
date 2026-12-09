package spring.beanLifeCycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class AnnotationBean {
	
	@PostConstruct
	public void init() {
		System.out.println("Annotation bean initialized");
	}
	
	public void execute() {
		System.out.println("Annotation bean is ready for use");
	}

	@PreDestroy
	public void destroy() {
		System.out.println("Annotation bean destroyed");
	}
}
