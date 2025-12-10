package JavaDemos;

public class D8Constructors {
	
	int a;
	
	D8Constructors(){ // it is default constructor created by complier
		// if we dont define it or create it, complier will automatically do it
		
		// also if there is any user defined constructor , compiler will not create any constructor then.
		
		System.out.println("This is a constructor");
	}

	public static void main(String[] args) {
		
		D8Constructors d1= new D8Constructors();// whenever we create a object , comnstructor wiull be clld automaticlly
        // it will give op as this is a constructor
		
		D8Constructors d2= new D8Constructors();
		// it willm print RThis is a constructor 2 times 
	}

}
