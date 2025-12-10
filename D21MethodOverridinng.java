package JavaDemos;

class Cals{
	
	void add() {
		System.out.println("HI");
	}
	
	void add(int a) {  // if we add final here then we can not over ride the method.. 
		System.out.println("Hello");
	}
	
	void add(int a, int b) {
		System.out.println("HI");
	}
	
	//void add(int a) {
		// it will not allow to override in the same class but we can do it in another class
	
	}


class multiplies extends Cals{
	// as this class is extending cal class , it will have above 4 methods inherited
	
	void add(int a) { // we can create it here with the same name and argument
		System.out.println("override");
	}
}
public class D21MethodOverridinng {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cals c1= new Cals();
		multiplies m1=new multiplies();
		
		c1.add();
		c1.add(2);
		c1.add(2, 3);
		m1.add(2); // this m1.add will point to the subclass method // override
		m1.add();
		

	}

}
 