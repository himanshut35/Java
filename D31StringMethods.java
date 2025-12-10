package JavaDemos;

public class D31StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1=" Java "; 
		
		int a=s1.length();  //method returns the no of characters present in string object.// it also counts spaces 
		                    //Return typ is int
		System.out.println(a);
		
		String s2="";
		boolean b= s2.isEmpty(); // it is used to check if the string is empty or not. Return typ is Boolean
		System.out.println(b);// true
		
		//contains
		String s3="I love india";
		boolean c= s3.contains("love");
		System.out.println(c);
		
		String s4="Java";
		String s5=new String("Java");
		
		System.out.println(s4==s5); //false
		// == operator compares the adress of the object in case of non primitive datatypes and value in case of primitve
		
		// equals - it compares the context
		System.out.println(s4.equals(s5)); // true as s4 also contains  "Java" and s5 also contains "Java"
		
		// s1.equalsIgnorecase(s2) - it ignores the case sensitivieness.
		
		//indexes - in java indexing starts from 0
		String s6="india";
		System.out.println(s6.indexOf('x')); // it iwll give -1 if that char is not present
		System.out.println(s6.indexOf('d')); // 2
		System.out.println(s6.indexOf("India"));// -1 ..char in ' d' and whole word in "India"
		System.out.println(s6.lastIndexOf('i')); //3 ...it iwll give the last index to whcih it appeared
		
		// replace
		String s7="I love Java";
		System.out.println(s7.replace("Java", "Selenuu")); // I love Selenuu
		
		// to read the character of String we use charAt
		String s8="Himanshu";
		System.out.println(s8.charAt(0)); // H
		System.out.println(s8.charAt(7)); // u
		//System.out.println(s8.charAt(10)); // it iwll give java.lang.StringIndexOutOfBoundsException error
		
		//Starts with and ends with
		String s9="I love kohli";
		System.out.println(s8.startsWith("H"));//true
		System.out.println(s9.startsWith("I"));//true
		System.out.println(s9.endsWith("kohli"));//true
		
		System.out.println(s8.toLowerCase());
		System.out.println(s8.toUpperCase());
		
		//trim is used to remove spaces before and after string
		String s10="  Java   "; // these spaces are called white spaces
		System.out.println(s10);       //    Java   .
		System.out.println(s10.trim());//Java - spaces trimmed
		
		//subString - we give start index and stop index and retrieve the data accordingly..wwe can retrieve by giving start
		// index also
		String s11="I love python";
		System.out.println(s11.substring(3, 9)); // ove py
		
		//split - divide the string into parts -it returns String array[]
		String s12=" i,love,cricket";
		String[] s=s12.split(","); // use space for space split
		//to print
		for(String ss:s) {
			System.out.println(ss); // i
			                        // love
			                        // cricket
		}                     
		
		
		
		
		

	}

}
