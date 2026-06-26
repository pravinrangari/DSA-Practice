//Sort an array in wave form
//Given a sorted array arr[] of integers (in ascending order), rearrange the elements in-place to form a wave-like array.
//An array is said to be in wave form if it satisfies the following pattern: arr[0] ≥ arr[1] ≤ arr[2] ≥ arr[3] ≤ arr[4] ≥ ...
//In other words, every even-indexed element should be greater than or equal to its adjacent odd-indexed elements (if they exist).
//Note: The given array is sorted in ascending order, and modify the given array in-place without returning a new array.
//Input: arr[] = [1, 2, 3, 4, 5] Output: [2, 1, 4, 3, 5]
//Explanation: Array elements after sorting it in the waveform are 2, 1, 4, 3, 5.
//Approach:Adjacent Pair Swapping
package ArrayProgram;
public class WaveArray {
	    void sortInWave(int arr[]){  //Wave form banane wala function.
	      int n = arr.length;      //Array ka size n me store kiya.
	      // swap adjacent elements
	      for (int i=0; i<n-1; i += 2){ //Har 2 index ke baad move karo (0, 2, 4, ...).
	        int temp = arr[i];  //Current element temporary variable me save kiya.
	          arr[i] = arr[i+1];  //Next element ko current position par rakha.
	           arr[i+1] = temp;  //Saved element ko next position par rakha (swap complete).
	        }
	    }
	    public static void main(String args[]){
	        WaveArray ob = new WaveArray();  //Class ka object banaya.
	        int arr[] = {1, 2, 3, 4, 5};   //Array create kiya.
	        ob.sortInWave(arr);  //Wave function call kiya.
	        for (int i : arr){   //Array ke sab elements ko ek-ek karke access karo.
	          System.out.print(i + " ");  //Elements print karo.
	        }
	    }
	}
