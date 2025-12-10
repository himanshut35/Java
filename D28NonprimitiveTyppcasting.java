package JavaDemos;

class Dogys{
	
	void speak() {
		System.out.println("Hello");
	}
}

class Leo extends Dogys{
	
	void eat() {
		System.out.println("Eats");
	}
	
	void speak() {
		System.out.println("base");
	}
}

public class D28NonprimitiveTyppcasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dogys d1=new Dogys();
		d1.speak();
		
		Leo l1=new Leo();
		l1.eat();
		
		// doing upcasting - converting subclass object to behave like any possible super class object type
		Dogys d2=new Leo(); // subclass object leo() is stored in super type Dogys d2..now Leo is super class
		                    // now Leo is super class and can access only super class i.e Dogys members
		d2.speak(); // speak is accessible as it is super class method 
		//d2.eat(); // eat is not accessible as it is sub class method
		
		//downcasting
		Leo l2=(Leo)d2;
		l2.eat();
		l2.speak();
		

	}

}
