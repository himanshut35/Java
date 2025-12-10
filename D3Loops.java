package JavaDemos;

public class D3Loops {

	public static void main(String[] args) {
		
		int[] a= {10,20,30,40,50};
		
		for(int i : a) //catchint the values of a in i
		{
			System.out.println(i); // 10,20,30,40 in new lines...
			//break; // it will only print 10 and stop the execution 
			if(i==30)
			{
				break; // it will wait till 30 and terminate the loop//10 20 30
			}
		}
	        

	}

}
