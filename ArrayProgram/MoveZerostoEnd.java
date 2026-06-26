//Move all Zeros to End of Array
//Given an array of integers arr[], move all the zeros to the end of the array 
//while maintaining the relative order of all non-zero elements.
//Examples: Input: arr[] = [1, 2, 0, 4, 3, 0, 5, 0]
//Output: [1, 2, 4, 3, 5, 0, 0, 0]
//Explanation: There are three 0s that are moved to the end.
//Two Pointer Approach
package ArrayProgram;
	public class MoveZerostoEnd {
	    public static void moveZeros(int[] arr) {
	        int j = 0; // Position for next non-zero element
	        // Move all non-zero elements to the front
	        for (int i = 0; i < arr.length; i++) { //i array ke har element ko ek-ek karke check karega.
	            if (arr[i] != 0) {      //Agar current element zero nahi hai to andar wala code chalega. 
	                int temp = arr[i];  //Current non-zero element ko temporary variable mein store kar lo.
	                arr[i] = arr[j];  //j position ka element i position par rakh do.
	                arr[j] = temp;  //Jo non-zero element temp mein save tha, use j position par rakh do.
	                j++;  //Agle non-zero element ke liye j ko next position par le jao.
	            }
	        }
	    }
	    public static void main(String[] args) {
	        int[] arr = {1, 2, 0, 4, 3, 0, 5, 0}; //Ek array banaya jisme kuch numbers aur zeros hain.
	        moveZeros(arr); //moveZeros() method ko call kiya.
	        //Ye array ke saare zeros ko end mein move kar dega.
	        for (int num : arr) {  //Ye for-each loop hai.
	        	//Array ke har element ko ek-ek karke num variable mein store karta hai.
	            System.out.print(num + " ");
	        }
	    }
	}
