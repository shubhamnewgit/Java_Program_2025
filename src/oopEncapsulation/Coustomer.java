package oopEncapsulation;

public class Coustomer {
	
	private String name;
	private int Age;
	private double salary;
	private boolean isActive;
	
	//constructor
	public Coustomer() {
		
	}
	
	
	public Coustomer(String name, int age, double salary, boolean isActive) {
		this.name = name;
		this.Age = age;
		this.salary = salary;
		this.isActive = isActive;
	}

	//getter/setter
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return Age;
	}

	public void setAge(int age) {
		Age = age;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public boolean getActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	
	
	

	

}
