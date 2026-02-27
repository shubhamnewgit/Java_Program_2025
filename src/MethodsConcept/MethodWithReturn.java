package MethodsConcept;

import java.util.ArrayList;
import java.util.Arrays;

public class MethodWithReturn {
	
	public int sum(int a, int b) {
		System.out.println("sum of num..");
		int sum = a+b;
		return sum;
	}
	
	public int mul(int a, int b) {
		System.out.println("Multiplication of num..");
		int mul = a*b;
		return mul;
	}
	
	//Array
	public String [] getDevices() {
		System.out.println("getting devices...");
		String devices[] = {"Hp", "assus", "macbook"};
		return devices;
	}
	
	
	//arraylist
	public ArrayList<String> getUserList() {
		System.out.println("Getting usre list...");
		ArrayList<String> users = new ArrayList<String>();
		users.add("shubham");
		users.add("pratik");
		users.add("vishal");
		return users;
		
	}

	public static void main(String[] args) {
		
		MethodWithReturn obj = new MethodWithReturn();
		
		int total = obj.sum(10, 20);
		System.out.println(total);
		
		int result = obj.mul(10, 20);
		System.out.println(result);
		
		//array
		String myDevices[] = obj.getDevices();
		System.out.println(Arrays.toString(myDevices));
		System.out.println(myDevices.length);
		
		//arraylist
		ArrayList<String> myUsers = obj.getUserList();
		System.out.println(myUsers);
		System.out.println(myUsers.size());
		
		myUsers.add("snehal");
		
		for(int i=0; i<=myUsers.size()-1; i++) {
			System.out.println(myUsers.get(i));
			
			if(myUsers.get(i).equals("snehal")) {
				System.out.println("fmale user is added..");
			}
		}
		
		
		
	

	}

}
