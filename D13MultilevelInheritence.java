package JavaDemos;

class Apples {
	int a=10;
	
	void test() {
		
	}
	static int b=40;
	
	static void run() {
		
	}
	
	Apples(){
		// this is default construcor..if u dont create it gets created automaticlly
		// constructors are not inherited...only variables and methods are inherited
	}
}

class redApples extends Apples{
	// int a =10 ; ...extends will inherit all the properties from Apple class
	int c=99;
	
}

class blackApple extends redApples{
	int d=77;
}

class blueApple extends blackApple{
	int d=78;
}


public class D13MultilevelInheritence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Apples a1= new Apples();
		System.out.println(a1.a);
		redApples a2=new redApples();
		System.out.println(a2.a);
		System.out.println(a2.b); //40
		blackApple b1=new blackApple();
		blueApple b2= new blueApple();
		
		System.out.println(b1.d);//77
		System.out.println(b2.d);//78
		

	}

}
