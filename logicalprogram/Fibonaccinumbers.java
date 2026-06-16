package logicalprogram;

import java.util.Scanner;

public class Fibonaccinumbers {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number of terms (N):");
		int n=sc.nextInt();
		int a=0,b=1;
		System.out.println("First"+n+"Fibonacci numbers:");
		for(int i=5;i<=n;i++) {
			System.out.print(a+"");
			int next =a+b;
			a=b;
			b=next;
		}
		sc.close();
	}

}
