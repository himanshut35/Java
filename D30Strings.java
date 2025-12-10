package JavaDemos;


public class D30Strings {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1= new String("Java"); //it will  create a object in nonconstant pool/Heap
		
		String s2="Java";// it will  create a object in constant pool
		
		String s3=new String("Java");//it will  create another object in nonconstant pool/Heap
		
		String s4="Java";// it will point to the same object as it will go and check in the constant pool and it will
		// find Java there so it will not create a new object. it will point to the already created object "Java"
		// we can verify it by using == operator...s2==s4 should be true as they both are referring to the same address
		
		System.out.println(s1==s3); //false
		System.out.println(s2==s4);//true
		
		//Strings are immutable- cant be modified
		
		
		
		
		

	}

}
