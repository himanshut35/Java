package JavaDemos;

public class D10ConstructorOverRiding {
	 
	int a;
	
		
	D10ConstructorOverRiding(int a){
		a=a*a;
		System.out.println(a);
	}
	
///	D10ConstructorOverRiding(int b){ // it will give error as ConstructorOverRiding is not possible in Java
	//	b=b*b;
		//System.out.println(b);
	//}
	

	public static void main(String[] args) {
		
		D10ConstructorOverRiding d1=new D10ConstructorOverRiding(5);
		System.out.println(d1.a);
		// 25 , 0
		

	}

}
