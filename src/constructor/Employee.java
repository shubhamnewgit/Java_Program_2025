package constructor;

public class Employee {
	
	String name;
	int age;
	double salary;
	
	
	public Employee(String name) {
		this.name = name;
	}
	
	public Employee(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	public Employee(String name, int age, double salary) {
		this.name = name;
		this.age = age;
		this.salary = salary;
		
	}
	
	
	public static void main(String[] args) {
		
		Employee emp = new Employee("Shubham");
		System.out.println(emp.name);
		
		Employee emp1 = new Employee("Akshay", 20);
		System.out.println(emp1.name + " " + emp1.age);
		
		Employee emp2 = new Employee("Deva", 29, 22.44);
		System.out.println(emp2.name + " " + emp2.age + " " + emp2.salary);
		
		

	}

}
