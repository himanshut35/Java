package JavaDemos;

public class D32Arrays1D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= new int[4]; 
		arr[0]=10;
		arr[0]=20;
		arr[0]=30;
		arr[0]=40;
		
		int []arr1= {2,7,9,4,65}; // another way of declaring array
		
		// to print
		for(int a:arr1) {
			System.out.print(a); //2 7 9 4 6 5
		}
		
		//or//
		
		for(int i=0;i<arr1.length;i++) {
			System.out.println(arr1[i]); // 2 7 9 4 6 5 in new lines
		}
	}

}
