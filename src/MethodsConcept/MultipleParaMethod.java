package MethodsConcept;

public class MultipleParaMethod {
	
	public void addition(int a, int b) {
		int sum;
		sum = a+b;
		System.out.println(sum);
	}
	
	public void mult(int a, int b, int c) {
		int mul = a*b*c;
		System.out.println(mul);
	}

	public static void main(String[] args) {
		
		MultipleParaMethod obj = new MultipleParaMethod();
		obj.addition(10,20);
		obj.mult(2, 3, 4);
	

	}

}
