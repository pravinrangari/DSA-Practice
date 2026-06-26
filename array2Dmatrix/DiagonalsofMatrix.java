
//Program to print the Diagonals of a Matrix
//Given a 2D square matrix, print the Principal and Secondary diagonals. 
//Examples : 
//Input: 
//   4              //matrix size
//   1 2 3 4
//   4 3 2 1
//   7 8 9 6
//   6 5 4 3
//  Output:
//  Principal Diagonal: 1, 3, 9, 3
//  Secondary Diagonal: 4, 2, 8, 6


package array2Dmatrix;

public class DiagonalsofMatrix {
		
		    public static void main(String[] args) {

		        int[][] array = {             //ye 4 × 4 matrix hai.
		            {1, 2, 3, 4},
		            {4, 3, 2, 1},
		            {7, 8, 9, 6},
		            {6, 5, 4, 3}
		        };

		        System.out.print("Principal Diagonal: ");             //:normal character
		        for (int i = 0; i < array.length; i++) {              //array.length=4 toh loop chalega  i=0,i=1,i=2,i=3
		            System.out.print(array[i][i] + " ");        //array[i][i] Ye 2D array ka element access karta hai.
		        }                                               //+ " " ye Element ke baad ek space add kar raha hai.

		        System.out.print("\nSecondary Diagonal: ");
		        for (int i = 0; i < array.length; i++) {
		            System.out.print(array[i][array.length - 1 - i] + " ");   //row = i Column = array.length - 1 - i
		                            //array.length = 4 // To column ban jayega: 4 - 1 - i  = 3 - i
		                            //Ab values:  i = 0  → array[0][3] i = 1  → array[1][2]  i = 2  → array[2][1]  i = 3  → array[3][0]
		
		        }
		    }
		}
	
	 