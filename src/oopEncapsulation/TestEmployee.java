package oopEncapsulation;

public class TestEmployee {

	public static void main(String[] args) {
		
		Employee emp = new Employee();
		
		emp.setName("shubham");
		System.out.println(emp.getName());
		
		emp.setAge(29);
		System.out.println(emp.getAge());
		
		emp.setSalary(22.33);
		System.out.println(emp.getSalary());

	}

}
