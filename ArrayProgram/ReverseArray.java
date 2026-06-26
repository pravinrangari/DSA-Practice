package ArrayProgram;
//Two pointer approach
public class ReverseArray {
	public static void main(String[] args) {

	   int[] arr = {1, 4, 3, 2, 6, 5};  // Input array
	   int start = 0;  // First pointer starts from beginning
	   int end = arr.length - 1;  // Second pointer starts from last index
	   while (start < end) {    // Run loop until both pointers meet
	   int temp = arr[start];   // Store first element in temp variable
	   arr[start] = arr[end];   // Put last element at first position
	   arr[end] = temp;  // Put temp value at last position
        start++;  // Move start pointer one step forward
	    end--;      // Move end pointer one step backward
	      }
	         System.out.print("Reversed Array: ");    // Print reversed array
	        
	        // For-Each loop starts
	        // 'num' variable will store each element of the array one by one
	        // ':' means traverse through all elements of arr
	        for (int num : arr) {
	        	
	        // Print the current element followed by a space
	        System.out.print(num + " ");
	        }
	    }
	}

