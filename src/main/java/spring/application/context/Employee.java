package spring.application.context;

import org.springframework.stereotype.Component;

@Component
public class Employee {
	
	private String emp_name;
	private int emp_age;
	
	public Employee() {}
	 public Employee(String emp_name, int emp_age) {
		 this.emp_name = emp_name;
		 this.emp_age= emp_age;
	 }
	 @Override
	 public String toString() {
		return "Employee [Name=" + emp_name + ", Age=" + emp_age + "]";
	 }
}
