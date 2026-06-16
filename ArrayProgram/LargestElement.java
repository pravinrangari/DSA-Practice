package ArrayProgram;

public class LargestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int[]arr= {10,45,3,99,27};
	int max=arr[0]; // assume first element is max
	for(int i=1;i<arr.length;i++) {              // int i=1 ,Loop index 1 se start hoga (array ka second element)
		                                         // i<arr.length , loop tab tak chalega jab tak i array ki length se chhota hai
		                                         //i++ ,Har iteration ke baad i ki value 1 se increse hogi 
		
		
		
		if(arr[i]>max) {         // iska use array me sabse bada number (maximum value) find karne ke liye hota hai
			
		max=arr[i];              // arr[i] ki value ko max variable mein store karna,ye usually max value find karte waqt use hota hai
		}                       
	}
 System.out.println("Largest Element :"+max);
	}

}
