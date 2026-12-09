package spring.beanLifeCycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class InterfaceBean implements InitializingBean, DisposableBean {

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("Interface bean initialized");
	}

	public void execute() {
		System.out.println("Interface bean is ready for use");
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("Interface bean destroyed");
	}

}
