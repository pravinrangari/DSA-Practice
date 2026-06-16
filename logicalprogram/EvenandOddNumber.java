package logicalprogram;

import java.util.Scanner;

public class EvenandOddNumber {
	public static void main(String[]args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter a Integer Number");
    int a= sc.nextInt();
    if(a%2==0)
    System.out.println("Given Number is Even Number");
    else System.out.println("Given Number is odd Number");
    
	}
}
