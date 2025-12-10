package JavaDemos;

public class D37TryCatchFinally {
	
	void test() {
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//try - code which can throw the exception is placed here
		// catch - exception which can occur
		//finally- it will always be executed irrespective of the exception handled or not
		
		System.out.println("1 limne");
		
		try {
			int a=10/0;
		}
		//catch(ArithmeticException e) {		
			//ArithmeticException e= new ArithmeticException(); - internally it is this
		
		catch(Exception e) { // i can also write Exception as it is the super class of runtime exception
			//Exception e=new ArithmeticException(); - internally nit is this
			System.out.println("no cant be divided by 0"); // no cant be divided by 0
		}
		finally {
			 int b=88/2;
			 System.out.println("the value of b is " + b); // the value of b is 44
		}
		
		//above we have given the correct exception..now try with wrong exception
		try {
			int a=10/0;
		}catch(ArrayIndexOutOfBoundsException i) {
		//	ArrayIndexOutOfBoundsException i = new ArithmeticException(); - by above line u r trying to say this
			// it can't stor this therefore it is not handled properly..
			System.out.println("no cant be divided by 0"); // it iwll not print this
		}
		finally { // this nblock will be executed though
			 int b=88/2;
			 System.out.println("the value of b is " + b); // the value of b is 44
		}
		
		D37TryCatchFinally d1=null;
		
		//d1.test(); // it will give NullPointerException
		try {
			d1.test();
		}catch(Exception e)
		{
			System.out.println("Nullpointer");
		}

	}

}
