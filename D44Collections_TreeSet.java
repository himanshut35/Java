package JavaDemos;

import java.util.LinkedHashSet;
import java.util.TreeSet;

public class D44Collections_TreeSet { // TreeSet displays inn sorted order...also dont allow duplicates
	                                  // can't store dissimilar data

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TreeSet<Integer> hs1= new TreeSet();
		hs1.add(10);
		hs1.add(1);  
		hs1.add(0);
		hs1.add(990);
		hs1.add(77);
		hs1.add(10); //1.it will not allow duplicates..it will not give error here but won't allow duplicates too
		
		System.out.println(hs1);//[0, 1, 10, 77, 990]
		
		for(int a : hs1) {
			System.out.println(a); // // 0 1 10 77 990
		}
		
		// to remove
		hs1.remove(10); // here we directly pass the object
		System.out.println(hs1); // [0, 1, 77, 990]
		
		// to verify it contain that or not
		System.out.println(hs1.contains(1)); // true
		
		TreeSet<String> hs2= new TreeSet();
		hs2.add("B");
		hs2.add("C");  
		hs2.add("a");
		hs2.add("DF");
		hs2.add("AA");
		hs2.add("Hunamns");
		
		System.out.println(hs2);
	}

	}
		

	


