package logicalprogram;

import java.util.Scanner;

public class FactorialNumber {
	//method iterative approach
	public static long factorialIterative(int n) {
		long fact=1;
		for(int i=1;i<=n;i++) {fact*=i;}
		return fact;	
	}
	public static void main(String[]args) {
		Scanner scanner=new Scanner(System.in);
		System.out.print("Enter a number:");
		int number=scanner.nextInt();
		long result=factorialIterative(number);
		System.out.println("Factorialm of"+number+"is:"+result);
		scanner.close();
	}

}
