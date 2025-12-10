package JavaDemos;

class Apple {
	int a=10;
	
	void test() {
		
	}
	static int b=40;
	
	static void run() {
		
	}
	
	Apple(){
		// this is default construcor..if u dont create it gets created automaticlly
		// constructors are not inherited...only variables and methods are inherited
	}
}
class redApple extends Apple{
	//int a =10 ; //...extends will inherit all the properties from Apple class
	
	int c=99;
}
public class D12Inheritence {
	public static void main(String[] args) {
		
		Apple a1= new Apple();
		System.out.println(a1.a);
		redApple a2=new redApple();
		System.out.println(a2.a);
		System.out.println(a2.b); //40
		
		// it will give 10 / 10 as op 

	}

}
