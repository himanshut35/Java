package JavaDemos;

class Abc{
	
	//Abc(){// default constructor
		//System.out.println("Hi");
	//}
	
	Abc(int a){
		System.out.println("Hi");
	}
}

class Cd extends Abc{
	
	Cd(){
		// when there is a relationship btw 2 classes(inheritance) compiler will automatically add the super keyword
		//super();// it is used to call the  super class constructor
		// super() ; it should be frst statement like this keyword 
		
		// in case of parameterized constructor and inheriting class we need to explicitly call n pass the parameters in super
		super(10);
		
		System.out.println("Bye");
		
	}
}

public class D29Superkeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cd c1=new Cd(); // when an object is created constructor is called automatically

	}

}
