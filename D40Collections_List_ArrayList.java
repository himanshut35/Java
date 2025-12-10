package JavaDemos;

import java.util.*;

public class D40Collections_List_ArrayList {

	public static void main(String[] args) {
		
		ArrayList arr= new ArrayList(); // 1.creating ArrayList
		
		arr.add(10); // 2.adding data ..we can add diferent types of data
		arr.add("Tomar");
		arr.add(true);
		arr.add(1.22);
		
		System.out.println(arr); //[10, Tomar, true, 1.22]
		// to print using enhanced for loop
		for(Object i : arr) { // we r using object bcz above arraylist contains all types of data and object is the
			// supermost class which can hold it....
			System.out.println(i); // it will print data one by one in new line
		}
		
		// what if i want to set that it should only hold int typ of data...pass wrapper class
        ArrayList<Integer> arr1= new ArrayList(); // creating ArrayList..Integer instead of int bcz collection is collection
                                                  
		
		arr1.add(10); // adding data ..we can add diferent types of data
		//arr1.add("Tomar"); // it will give error :he method add(Integer) in the type ArrayList<Integer> 
		//is not applicable for the arguments (String)
		arr1.add(99);
		arr1.add(122);
		
		System.out.println(arr1); //[10, 99, 122]
		
		arr1.add(0, 765);// it will add 765 at 0 index...add(int index,object element)
		
		System.out.println(arr1);//[765, 10, 99, 122]
		 
		// 3. reading data - .get(int index)
		System.out.println(arr1.get(3)); //122
		
		// to print all data
		for(int i=0;i<arr1.size();i++) {
			System.out.println(arr1.get(i)); // it will print all the values
		}
		
		// 4. Modifying data
		arr1.add(0, 22); // it will add the value at 0 index by 22 and will shift others by +1 index
		// it is also called bit shifting
		System.out.println(arr1);//[22, 765, 10, 99, 122]
		
		//5. to remove
		arr1.remove(1); // remove the value at 1 index
		System.out.println(arr1); //[22, 10, 99, 122]
		
		// to search
		System.out.println(arr1.contains(122)); // true
		System.out.println(arr.contains("Himanshu")); // false
		System.out.println(arr.contains("Tomar")); // true...in arr there is tomar
	}

}
