package JavaDemos;

abstract class Tetss{
	
   void display() { // to use void display method we can also declare it as static and directly call in the main method
		             // Tetss.display();
		System.out.println("jiji");
	}
	
	abstract void run(); // to run display method without declaring it as static we had to add implementation to it
	                     // by extending and providing implementation
}

class Demo extends Tetss{ // it will give error bcz it will inherit 2 methods and run method is abstract so we need
	                      // to declare it as abstract class but we can also implements the abstract method by
	                       // method over riding
	//if we do not want to declare class as abstract then we need to give implementation to the abstract mthoh
//abstract class Demo extends Tetss{
	// 2 methods are inherited
	// display
	//run - it is abstract method
	
	void run() { // here we r overridin abstract method
		System.out.println("Implementation");
	}
}	



public class D24AbstractClassImplementation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Tetss.display(); if we declare the display method as sttaic we can directly cll it 
		
		Demo d1=new Demo();
		d1.run();
		d1.display();

	}

}
