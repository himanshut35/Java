package JavaDemos;

class A{
	int a=8;
	
	void test() {
		System.out.println("Hi");
	}

}

class B extends A{
	int bb=55;
	
}

class C extends A{
	
}
public class D14HierarchicalInheritence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A a1=new A();
		a1.test();
		System.out.println(a1.a);
		a1.test();

	}

}
