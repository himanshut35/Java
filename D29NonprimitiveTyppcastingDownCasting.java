package JavaDemos;

class Dogyss{
	
	void speak() {
		System.out.println("Hello");
	}
}

class Leos extends Dogyss{
	
	void eat() {
		System.out.println("Eats");
	}
}
public class D29NonprimitiveTyppcastingDownCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dogyss d1=new Dogyss();
		d1.speak();
		
		Leos l1=new Leos();
		l1.eat();
		
		Dogyss d2=new Leos(); // upcasting--d2 is the upcasted object
		d2.speak();
		
		
		//DownCasting - converting upcasted object to behave like sub class typ
		
		//Leos l2=(Leos) new Dogyss(); // Direct downcasting not possible - error - Complie time error
                                     // using ()casting operator we get ClasscastException
		
		// only upcasted objects can be downcasted
		Leos l2=(Leos)d2;
		// as it is downcasted , we can use both the mthods of sbclass now
		l2.eat();
		l2.speak();
	}

}
