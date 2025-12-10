package JavaDemos;

class Cal{
	
	void add() {
		System.out.println("HI");
	}
	
	void add(int a) {
		System.out.println("Hello");
	}
	
	void add(int a, int b) {
		System.out.println("HI");
	}
	
	void add(int a , float b) {
		System.out.println("HI");
	}
}

class multiply extends Cal{
	// as this class is extending cal class , it will have above 4 methods inherited
	
	
	void add(float b,int a) {
		System.out.println("Hi");
	}
	
	void add(int a) {
		System.out.println("Himanshh7");
	}

}

public class D20MethodOverLoading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cal c1= new Cal();
		c1.add();
		c1.add(3);
		c1.add(3, 4);
		c1.add(3, 04);
		
		multiply m1=new multiply();
		m1.add((float) 35.3, 2);
		m1.add(2);

	}

}
