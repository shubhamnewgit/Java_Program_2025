package oopAbstraction;

public abstract class Page {
	
	//We can not create object of abstract class
		//we can have abstract method and non abstract method also
		// no default method allow in abstract class
		//in abstract class can have only non abstract method also
		// no abstract method---0% abstraction
		// only abstract method ---100% abstraction
		// abs + non Abs -- partial abstraction
		// 0 to 100 % abstraction is possible with abstract class
		// can we create constructor of abstract class ??--- yes we can create
		// if we have child class constructor and parent class constructor then which constructor execute first? what will be the sequence?---> seq is always first parent and then child
		// 
	
	public Page() {
		System.out.println("page constructor...");
		
	}
	
	public abstract void title();
	
	public abstract void url();
	
	
	public static final void displayPageLogo() {
		System.out.println("page ---displayPageLogo");
	}
	
	public void footer() {
		System.out.println("page---footer");
	}
	
	
	public void pagetimeOut() {
		System.out.println("Page time out 20sec...");
	}

}
