package JavaDemos;

interface Idemo1{
	
	void test(); //= public abstract void test();
	
	int i=8; // it contains only final variables
	         // public final static int i=8;
}

interface Idemo2{
	
	void test();
}

class demoo1 implements Idemo1,Idemo2{ // it is giving error so to remove it either declare the class as abstract or 
	                         // implementation to the void test() abstract method
	
	public void test() { // remember to declare method as public
		System.out.println("Hi");
	}
	
}

class demoo2 implements Idemo1,Idemo2{ // we can achieve multiple inheritance(1 child having 2 parents) using interfaces.
	                                  // bcz interface contains a method without body 
	                                  // there will be no conflicts which method to call
	
	public void test() {
		
	}
	
	public void run() {
		
	}
	
}
interface demoo3 extends Idemo1{
	
}

public class D26Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// we can directly cll them as they are static
		
		System.out.println(Idemo1.i); //8
		demoo1 d1=new demoo1();
		d1.test();

	}

}
