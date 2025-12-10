 package JavaDemos;

public class D34WrapperClassBoxing_Unboxing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		byte b=10; // primitive datatype
		
		//converting primitive datatype into non primitive = boxing ...to achieve 100 0bject orientation
		Byte b1= new Byte(b); // it will create object in non constant pool/heap memory....new keyword
		System.out.println(b1);//10
		
		//---------OR-----------------
		Byte b2=b; // it will create object in constant pool
		System.out.println(b2);//10
		
		//unboxing - converting non primitive to primitive datatype
		Integer i=89;
		int i1=i;
		System.out.println(i1);//89
		
		// Interbiew question
		// how to conveert int to String		
		int j=8;
		Integer j1=j;
		String s=j1.toString();
		System.out.println(s);
		
		//how to convert String to int
		String str="123";  // if it contains characte , it will give NumberFormatException
		Integer i2= new Integer(str); // string is converted to itneger
		int i3=i2;
		System.out.println(i3); // 123
		
		
		int a=1;
		int c=1;
		
		while(a++<=5) {
			c+=a;
		}
		System.out.println(a+ ".." + c); //7 21
		

	}

}
