package JavaDemos;

class Calls{
	
	static void add(int a) {
		System.out.println("hello");
	}
	
	static void add(int a , int b) {
		System.out.println("Double hello");
	}
}

class sub extends Calls{
	
	static void add(int a) {
		System.out.println("news");
	}
}

public class D22MethodHiding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calls c1=new Calls();
		c1.add(2);// hello
		c1.add(3, 4); // double hello
		
		sub s1=new sub();
		s1.add(5); // it will print news

	}

}
