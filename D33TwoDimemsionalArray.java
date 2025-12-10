package JavaDemos;

public class D33TwoDimemsionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//int arr[][] = new int[row - mendatory][col - optional];
		
		int arr[][] = new int[2][2];// even if we dont give valuenin col it is ok
		
		arr[0][1]=30;
		arr[1][1]=20;
		
		//another way is
		
		int arr1[][]= {{10,20},{30,5},{9,00},{33,55}};
		System.out.println(arr1[3][1]); //55
		
		String str[][]= {{"A","B"},{"D","C"},{"E","F"},{"G","H"}};
		
		// to print array
		
		for(int []a : arr1) { // read the rows....[]a bcz it is returning single dimension array
			for(int i : a) { // read the coloumn from each row...we r not using[] bcz we r returning single  data
				System.out.print(i + "---");
			}
			System.out.println(); // after reading all coloumns from the row, move to next line
		}
		
		int arr2[][]= {{10,20,77,8},{30,5,22},{9,00},{33,55}}; // jagged array where we can have different col size for each row
		for(int []a : arr2) { // read the rows
			for(int i : a) { // read the coloumn from each row
				System.out.print(i + " ");
			}
			System.out.println(); // after reading all coloumns from the row, move to next line
		}

	}

}
