package JavaDemos;

public class D17ThiskeywordinConstructor {
	
	D17ThiskeywordinConstructor(String s){
		System.out.println("hi");
	}
	
	D17ThiskeywordinConstructor(int a){
	
		 this("Himanshu"); // here it refers to the above constructor and it needs to be declared at the beginning
		// Himanshu because there is String s in above constructor
		//to call one constructor in another constructor
		//use only this() for default constructor
		System.out.println("bye");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		D17ThiskeywordinConstructor d1=new D17ThiskeywordinConstructor(8);
        // it will print only be but if we add this() in second constructor it will refer to first constructor and
		// print hi and bye
	}

}
