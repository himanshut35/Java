package JavaDemos;

public class D6Staticnonstatic { // static  is only applicable on global variables and methods
	
	int a=10; // non static
	static int m=20; // static variable
	
	void test() { // non static method
   //static int b=30; // it is giving error as we cant create local variable as static or non static
	}
	
	static void run() {// static method
		System.out.println("hello");
		
	}

	public static void main(String[] args) {
		
	//	System.out.println(m); 
		run(); 
		// above code will print 20 and hello
		
		m=99;
		System.out.println(m); // it will print 99....
		
		

	}
	

}
