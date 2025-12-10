package JavaDemos;

import java.util.HashSet;

public class D42Collections_HashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet hs= new HashSet();
		
		hs.add(10);
		hs.add(10); // 1.it will not allow duplicates..it will not give error here but won't allow duplicates too 
		hs.add(20);
		hs.add(90);
		
		System.out.println(hs);// [20, 10, 90] ...2.also order of insertion is not maintained....no index concept here 
        
		// to print
		for(Object i : hs) { // object bcz we have not added any Datatype in HashSet
			System.out.println(i); // 20 10 90 in new lines
		}
		
		//adding datatypeHashSet hs= new HashSet();
		HashSet<Integer> hs1= new HashSet();
		hs1.add(10);
		hs1.add(1); // 1.it will not allow duplicates..it will not give error here but won't allow duplicates too 
		hs1.add(0);
		hs1.add(990);
		
		System.out.println(hs1);
		
		for(int a : hs1) {
			System.out.println(a); // 0 1 10 990
		}
		
		// to remove
		hs1.remove(10); // here we directly pass the object
		System.out.println(hs1); // [0, 1, 990]
		
		// to verify it contain that or not
		System.out.println(hs1.contains(1)); // true
	}

}
