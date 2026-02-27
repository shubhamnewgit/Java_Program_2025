package constructor;

public class Registration {
	
	String name;
	String emailid;
	String phonno;
	String city;
	String dob;
	int age;
	
	
	public Registration (String name, String emailid) {
		this.name = name;
		this.emailid = emailid;
	}
	
	
	public Registration(String name, String emailid, String phonno) {
		this.name = name;
		this.emailid = emailid;
		this.phonno = phonno;
	}
	

	public Registration(String name, String emailid, String phonno, String city) {
		this.name = name;
		this.emailid = emailid;
		this.phonno = phonno;
		this.city = city;
	}
	
	
	public Registration(String name, String emailid, String phonno, String city, String dob) {
		super();
		this.name = name;
		this.emailid = emailid;
		this.phonno = phonno;
		this.city = city;
		this.dob = dob;
	}
	
	
	public Registration(String name, String emailid, String phonno, String city, String dob, int age) {
		this.name = name;
		this.emailid = emailid;
		this.phonno = phonno;
		this.city = city;
		this.dob = dob;
		this.age = age;
	}

	
	
	public static void main(String[] args) {
		
		Registration r1 = new Registration("Shubham", "Shubham@gmail.com");
		System.out.println(r1.name + " " + r1.emailid + " " +r1.phonno +" " + r1.city + " " +r1.dob + " " +r1.age);
		
		Registration r2 = new Registration("Akshay", "Akshay@gamil.com", "09788646343");
		System.out.println(r2.name + " " + r2.emailid + " " +r2.phonno +" " + r2.city + " " +r2.dob + " " +r2.age);
		
		Registration r3 = new Registration("Deva", "Deva@gmail.com", "908764334", "Mumbai");
		System.out.println(r3.name + " " + r3.emailid + " " +r3.phonno +" " + r3.city + " " +r3.dob + " " +r3.age);
		
		Registration r4 = new Registration("Snehal", "Snehal@gmail.com", "98568696", "wardha", "10/05/94", 29);
		System.out.println(r4.name + " " + r4.emailid + " " +r4.phonno +" " + r4.city + " " +r4.dob + " " +r4.age);
		
		
	}

}
