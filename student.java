package workshop7;

public class student {
	
	String name;
	int age;
	
	public student(String name, int age) {
		this.name = name;
		this.age = age;
		
	}
	
	public String getname() {
		return name;
	}
	
	public int getage() {
		return age;
	}
	
	
	@Override
	public String toString() {
		return " Student Name: " + name + ","+ age;
	}
}
