package JavaDemos;

public class D7CallingNonStaticInStatic {
	
	int a=30;
	static int b=8;
	void run() {
		System.out.println("Hello");
	}

	public static void main(String[] args) {
		
		// to use non static methods and var we need to create a object of that class
		D7CallingNonStaticInStatic d1= new D7CallingNonStaticInStatic(); // each pbject has its own copy of nonstatic member
		
		d1.run();
		System.out.println(d1.a);//30
		d1.a=99;
		System.out.println(d1.a);
		// hello and 99
		
		D7CallingNonStaticInStatic d2=new D7CallingNonStaticInStatic();
		d2.run();
		d2.a=77;
		System.out.println(d2.a); //77
		
		//b=99;
		System.out.println(b);//99
		
		System.out.println(b); ///;/99
		

	}

}
