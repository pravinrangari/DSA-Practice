package ArrayProgram;

public class DuplicateArray {
	public static void main(String[]args) {
		//Initialize array
	int[]arr= {1,2,3,4,2,7,8,8,3,9};
	System.out.println("Duplicate elements in given array.");
	//Finding logic for duplicate element
	for (int i=0;i<arr.length;i++)
	{
	
	for(int j=i+1;j<arr.length;j++) {
	  if(arr[i]==arr[j]) {
	System.out.println(arr[i]);
		  
	 
	}
	}
	}
	}
 }