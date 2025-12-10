package JavaDemos;

public class D27TypeCasting_Primitive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		byte a=8;
		int b=a; // autowidening primitive typcasting - smaller to bigger datatype
		System.out.println(b); //8
		
		int c=1;
		byte d=(byte)c; // () are called casting operators
		// with the help of casting operators we can convert bigger datatype to smaller datatype known as Explicit narrowing
		// here int c will be converted into byte and will be stored in d..() should be before variable
		System.out.println(d); // 10
		
		int e=130;
		byte f=(byte)e;
		System.out.println(f);// it will give -126 bcz byte ranges from -128 to 127 and as soon as it crosses 127 it starts 
		                      // from -128.....its  like a loop..
		// -128 -127 -126- 125-------0123----9-10......................125 126 127
		//  128 129   130  131

	}

}
