package JavaDemos;

abstract class Test{
	
	void display() {// concrete method...i.e method with body
		
	}
	
	//void run(); // it does not have body but we cant create like this..we need to use abstract keyword
	abstract void run();// declare method-Abstract method
	// it will give error as abstract method can only be kept in abstract class..add abstract kywrd in class
}
public class D23Abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Test t1=new Test(); //it will not allow to create object of abstract class bcz when we will try to access
		// abstract mehtod , it will not find anything i.e no implementation

	}

}
