package JavaDemos;

import java.util.Scanner;

public class D5Switchesassng {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the color");
		String a= sc.nextLine();
		switch(a) {
		case "green":
			System.out.println("Vehicle can go");
			break;
			
		case "yellow":
			System.out.println("Vehicle can see");
			break;
			
		case "red":
			System.out.println("Vehicle cant go");
			break;	
			
			
		}

	}

}
