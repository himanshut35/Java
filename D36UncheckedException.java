package JavaDemos;

public class D36UncheckedException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//unchecked exception are checked at the time of execution
		
		
		System.out.println("1 line");
		
		//int a=10/0; // the program will terminate here with exception ArithmeticException
		// it needs to be handled before moving forward
		
		try {
			int a=10/0;
		}catch(ArithmeticException e) {
			System.out.println("No cant be divided by zero");
		}
		
		System.out.println("2 line");
	

	}

}
