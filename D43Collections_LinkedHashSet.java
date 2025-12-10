package JavaDemos;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class D43Collections_LinkedHashSet { // HashSet and LinkedHashSet are same ...the only difference is that
	// in HashSet insertion order is not maintained while in LinkedHashSet it is maintained.

	public static void main(String[] args) {
		
		LinkedHashSet<Integer> hs1= new LinkedHashSet();
		hs1.add(10);
		hs1.add(1); // 1.it will not allow duplicates..it will not give error here but won't allow duplicates too 
		hs1.add(0);
		hs1.add(990);
		
		System.out.println(hs1);//[10, 1, 0, 990]
		
		for(int a : hs1) {
			System.out.println(a); // // 10 1 0 990
		}
		
		// to remove
		hs1.remove(10); // here we directly pass the object
		System.out.println(hs1); // [1, 0, 990]
		
		// to verify it contain that or not
		System.out.println(hs1.contains(1)); // true
	}

	}


