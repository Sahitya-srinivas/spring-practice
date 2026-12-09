package spring.bean.factory;

public class Student {

	private String student_name;
	private int student_age;
	
	public Student() {
		
	}

	public Student(String student_name, int student_age) {
		this.student_name = student_name;
		this.student_age = student_age;
	}
	
	public void setStudent_name(String student_name) {
		this.student_name = student_name;
	}

	public void setStudent_age(int student_age) {
		this.student_age = student_age;
	}

	@Override
	public String toString() {
		return "Student [Name=" + student_name + ", Age=" + student_age + "]";
	}
}