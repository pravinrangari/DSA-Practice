//Rotate an Array by d - Counterclockwise or Left
//Given an array of integers arr[] of size n, the task is to rotate the array elements to the left by d positions.
//Examples:Input: arr[] = [1, 2, 3, 4, 5, 6], d = 2 Output: [3, 4, 5, 6, 1, 2]
//Explanation: After first left rotation, arr[] becomes [2, 3, 4, 5, 6, 1] and after the second rotation, arr[] becomes [3, 4, 5, 6, 1, 2]
//Naive Approach :(One-by-One Rotation)

	// Java Program to left rotate the array by d positions
	// by rotating one element at a time

	package ArrayProgram;
	import java.util.Arrays;
	   public class RotateArray { 
	    static void rotateArr(int[] arr, int d) {  //// Function to left rotate array by d positions
	        int n = arr.length;  //Array ka size n me store kar liya.
	        for (int i = 0; i < d; i++) {   // Repeat the rotation d times
	            // Left rotate the array by one position
	            int first = arr[0]; //Saved first element ko end me rakh do.
	            for (int j = 0; j < n - 1; j++) {  //Sab elements ko ek position left shift karo.
	                arr[j] = arr[j + 1];
	            }
	            arr[n - 1] = first;  //Saved first element ko end me rakh do.
	        }
	    }
	    public static void main(String[] args) {
	        int[] arr = { 1, 2, 3, 4, 5, 6 };  //Array create kiya.
	        int d = 2;  //Array ko 2 positions left rotate karna hai.
	        rotateArr(arr, d); //Function call hua.
	        for (int i = 0; i < arr.length; i++) //Array ke sab elements traverse karo.
	            System.out.print(arr[i] + " ");
	    }
	}


