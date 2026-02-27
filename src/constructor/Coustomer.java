package constructor;

public class Coustomer {
	
	String name;
	int age;
	String devices[];
	
	
	public Coustomer(String name, int age, String[] devices) {
		this.name = name;
		this.age = age;
		this.devices = devices;
	}
	
	public String[] getDevicesInfo() {
		System.out.println("getting devices");
		return devices;
	}
	
	public int getDevicesCount() {
		System.out.println("Getting devices count");
		return devices.length;
	}
	
	

}
