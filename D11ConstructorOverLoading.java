package JavaDemos;

public class D11ConstructorOverLoading {
	
	D11ConstructorOverLoading(int a){
		System.out.println("Integer");
	}
	
	D11ConstructorOverLoading(int a , int b){
		System.out.println("Integer with 2 parameters");
	}
	
	D11ConstructorOverLoading(String a){
		System.out.println("String");
	}
	
	D11ConstructorOverLoading(int a , boolean b){
		System.out.println("H");
	}
	
	D11ConstructorOverLoading(boolean a, int b){ // we can chnge the sequence
		System.out.println("Changeing sequenced");
	}
	
	void show() {
		System.out.println("byeeee");
	}
      
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		D11ConstructorOverLoading d1= new D11ConstructorOverLoading(20);
		d1.show();
		
		D11ConstructorOverLoading d2= new D11ConstructorOverLoading(10,20);
		d2.show();
		
		D11ConstructorOverLoading d3= new D11ConstructorOverLoading("Hello");
		
		D11ConstructorOverLoading d4= new D11ConstructorOverLoading(2,true);
		
		D11ConstructorOverLoading d5= new D11ConstructorOverLoading(true,3);
		

	}

}
