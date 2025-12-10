package JavaDemos;

public class D9ParameterizedConstructor {
	
	int a;
	
	D9ParameterizedConstructor(int b){
		a=b+b;
		System.out.println(a);
		System.out.println("Hi");
	}
	
	void show() {
		System.out.println("byeeee");
	}
	

	public static void main(String[] args) {
		
		//D9ParameterizedConstructor d1=new D9ParameterizedConstructor(); // it will give eroor as we need to pass parameter
		                                                                // to it as we have created a prmtrzd cons above.
		
		
		D9ParameterizedConstructor d1=new D9ParameterizedConstructor(30); // it will give op as 60 and Hi
		d1.show();
		

	}

}
