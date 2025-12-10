 package JavaDemos;

public class D2Switch {

	public static void main(String[] args) {
		
		int a=1;
		
		switch(a) {
		case 1 : System.out.println("first");
		        // break;
		case 2 : System.out.println("second");
		        // break;
		case 3 : System.out.println("third");
		         break;
		case 4 : System.out.println("fourth");
		         break; // it will stop the execution
		case 5 : System.out.println("fifth");
		         break;
		case 6 : System.out.println("sixth");
		          break;
		// it will execute from fourth and so on...to overcome thus we need to use break statement
		
		default : System.out.println("do the best"); // it will get print if a value is greater than no of cases.
		// means no matchiung case si found...we can write it anywhere in the switch 
		}

	}

}
