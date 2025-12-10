 package JavaDemos;

class Bank{
	
	private int accountBalance=9000;// this is a restricted data bcz of private.so how do to read or set he value
	// we can do it by using getter and setter method
	// private can be accessed within class
	
	int getAccountBalance() {  //getter method..it returns a value...name can be anything 
		System.out.println(accountBalance);
		return accountBalance; 
	}
	
	//private int wdraw;
	//void withdraw(int withdrawAmount) {
		// wdraw=withdrawAmount;
	//}
	
	//use as per req...you want to get or set the data
	
	
	
	void setAccountBalance(int amount) { // setter method..it does not return a value..its return type should be void
		accountBalance=accountBalance-amount;
		
		
		System.out.println(accountBalance);	
	
	}
}

public class D19Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Bank b1=new Bank();
		b1.getAccountBalance();//9000
		
		//b1.withdraw(5000);
		b1.setAccountBalance(5000);//4000

	}

}
