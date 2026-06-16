package logicalprogram;

import java.util.Scanner;

public class ArmstrongNumber {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int backup=num;
		int sum=0;
		while(num>0) {
		sum=sum+(num%10)*(num%10)*(num*10);
		num=num/10;
		}
		if(sum==backup) {
		System.out.println("Armstrong");
		} else {
			System.out.println("Not Armstrong");
			
		}
	}

}
