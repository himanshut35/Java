package JavaDemos;

public class D1Methods {// method can return only 1 value at a time.

	public static void main(String[] args) {
		
		//int a=20;
		//int b=30;
		//int v=addition(a,b);// we can do like this also 
		int v=addition(10,20); // here directly passing value 
		System.out.println(v); //30
	}
		
		 static int addition(int a, int b){ // here int bcz result is int
			
			int result=a+b;
			
			//System.out.println(result);'
			return result; 
			 // when returning ...add the datatype above...
			// return data when you want to use it for some other operation
	
		}

	}


