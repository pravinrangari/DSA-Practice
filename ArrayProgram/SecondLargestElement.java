package ArrayProgram;

public class SecondLargestElement {
public static void main(String[]args) {
	int[]arr= {10,5,20,8,20,15};
	int highest=0;
	int secondhighest=0;
	for(int num:arr) {
	 if(num>highest) {
		 secondhighest=highest;
		 highest=num;
	 } else if(num>secondhighest&&num!=highest) {
		 secondhighest=num;
	
	 }
	}
	System.out.println("second highest element:"+secondhighest);
}
}
