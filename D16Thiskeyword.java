package JavaDemos;



public class D16Thiskeyword {
	
	int a=9;
	
	void test(int a) { // difference btw this a and a=9 is ..a=9 is global variable and int a here is method variable
		this.a=a;// local only...this is also variable hiding
		// here a's value above will not change
		System.out.println(a);//60
		
		// this.a=a; //this.a refers to the current class object...here to the a=9 and a is local variable and this.a is global
		// use only when there is variable hiding ..like having same variable name ....
	}
	
	void test2() {
		test(5);// we can directly call a non static method into another non static method
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		D16Thiskeyword d1=new D16Thiskeyword();
		System.out.println(d1.a);//9
		d1.test(60); //60
		System.out.println(d1.a);//60
		
		//if we dont use this keyword , it will give 9 ,60 ,9
		// it will give op as 9/9 but after using this.a ..it will give op as 9/60

	}

}
