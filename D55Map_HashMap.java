package JavaDemos;

import java.util.HashMap;
import java.util.Set;

public class D55Map_HashMap { // stores the data in key value pair.
	 // Can store duplicates but the key shoiuld be different
	 // if same key is given 2 values, it will take the 2 key value .
	// key should be unique

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap hs=new HashMap();
		
		// LinkedHashMap hs= new LinkedHashMap();
		// TreeMap hs=new TreeMap(); // it will display in ascending order of keys..
		
		hs.put(1, "ABC");
		hs.put(2, 2);
		hs.put(9, "Car");
		hs.put(4, 2);
		
		
		System.out.println(hs); // {1=ABC, 2=2, 4=2, 9=Car}
		
        HashMap<Integer,String> hs1=new HashMap();
		
		hs1.put(1, "ABC");
		hs1.put(2, "2");
		hs1.put(9, "Car");
		hs1.put(4, "kk");
		hs1.put(2, "D"); // it will 2 = D...
		
		System.out.println(hs1); //{1=ABC, 2=D, 4=kk, 9=Car}
		
		hs1.get(2); // to read the data...here 2 is the key 
		System.out.println(hs1.get(2)); // D
		
		// .keySet() is used to return the set of keys
		Set<Integer> s= hs1.keySet(); // set <Integer> bcz key  is having integer typ
		System.out.println(s); // [1, 2, 4, 9]
		
		// to print
		for(Integer i:s) {
			System.out.println(hs1.get(i)); // ABC  D  kk   Car
		}
		
		System.out.println(hs1.containsKey(2));//true ..containsKey
		System.out.println(hs1.containsValue("kk"));//true....containsValue
		
		// to remove
		hs1.remove(2); // pas key to it
		System.out.println(hs1); //{1=ABC, 4=kk, 9=Car}
		
		hs1.remove(1, "ABC"); // pass key and value both
		System.out.println(hs1);//{4=kk, 9=Car}
		
		//size is present in all the collections
		System.out.println(hs1.size());//2

	}

}
