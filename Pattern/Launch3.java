package Pattern;

public class Launch3 {
public static void main(String[]args) {
	int n=5;
	for(int i=1;i<=n;i++) {
	//SPACE
	for(int j=1;j<=n+1-i;j++) {
		System.out.print("");
	}
	//STAR 
	for(int j=1;j<=i+(i-1);j++) {
		System.out.print("*");
	}
	System.out.println();
	}
}
}
