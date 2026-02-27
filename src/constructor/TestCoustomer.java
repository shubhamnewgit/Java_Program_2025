package constructor;

import java.util.Arrays;

public class TestCoustomer {

	public static void main(String[] args) {
		
		String d[] = {"laptop", "Mouse", "Headphones"};
		
		Coustomer cs = new Coustomer("Shubham", 29, d);
		//System.out.println(Arrays.toString(cs.devices));
		//System.out.println(Arrays.toString(d));
		
		String rahulDev [] = cs.getDevicesInfo();
		System.out.println(Arrays.toString(rahulDev));
		
		int count = cs.getDevicesCount();
		System.out.println(count);

	}

}
