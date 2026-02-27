package oopEncapsulation;

public class TestCoustomer {

	public static void main(String[] args) {
		
		//CRUD ---> Create Retrive  Update  Delete
		//1st : ceate use case with value
		//POST
		Coustomer cs = new Coustomer("Shubham", 29,20.220, true);
		//GET call
		System.out.println(cs.getName() + " " + cs.getAge() + " " + cs.getSalary() + " " + cs.getActive());
		//PUT call // update values
		cs.setAge(35);
		cs.setSalary(40.00);
		//GET
		System.out.println(cs.getName() + " " + cs.getAge() + " " + cs.getSalary() + " " + cs.getActive());
		
		//2nd : create use case without value
		
		Coustomer cs1 = new Coustomer();
		//GET
		System.out.println(cs1.getName() + " " + cs1.getAge() + " " + cs1.getSalary() + " " + cs1.getActive());
		
		//POST
		cs1.setName("Snehal");
		cs1.setAge(29);
		cs1.setSalary(89.00);
		cs1.setActive(true);
		//GET
		System.out.println(cs1.getName() + " " + cs1.getAge() + " " + cs1.getSalary() + " " + cs1.getActive());
		//PUT
		cs1.setAge(31);
		cs1.setSalary(90.00);
		//GET
		System.out.println(cs1.getName() + " " + cs1.getAge() + " " + cs1.getSalary() + " " + cs1.getActive());

	}

}
