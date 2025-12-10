 package JavaDemos;

public class D35Exceptions_Checked {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		
		//checked exceptions -the exceptions whuch are check by the compiler at the time of compilation
		// eg : InterruptedException....remember in  Thread.sleep(2000);
		//We can handle using throws declaration OR try catch block
		//Throws keyword is used to handle checkced exception and is declared in method signature
		// it will tell you at time only when u write the code..
		
		System.out.println("1 line");
		
		//Thread.sleep(2000); // it throws exception whiuch needs to be handled at the time of compilation only
		// eithee we can add throws declaration in the method signature.. it will add throws InterruptedException this
		// or we can use try catch block
		
		try {
			Thread.sleep(2000); 
		}catch(InterruptedException e) {
			System.out.println("Exception handled");
		}
		
		System.out.println("2 line");

	}
 
}
