//NextPermutation
//Given an array of integers arr[] representing a permutation (i.e., all elements are unique and arranged in some order),
//find the next lexicographically greater permutation by rearranging the elements of the array.
//If such a permutation does not exist (i.e., the array is the last possible permutation), 
//rearrange the elements to form the lowest possible order (i.e., sorted in ascending order).
//Examples:Input: arr[] = [2, 4, 1, 7, 5, 0] Output: [2, 4, 5, 0, 1, 7]
//Explanation: The next lexicographically greater arrangement of the elements in the array arr[] is [2, 4, 5, 0, 1, 7].
//optimal greedy approach
package ArrayProgram;
import java.util.Arrays;

public class NextPermutation {
   public static void nextPermutation(int[] arr) {
        int n = arr.length;
        // Step 1: Find pivot
        int i = n - 2;
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }
        // Step 2: Find just greater element and swap
        if (i >= 0) {
            int j = n - 1;
            while (arr[j] <= arr[i]) {
                j--;
            }
            swap(arr, i, j);
        }
        // Step 3: Reverse the suffix
        reverse(arr, i + 1, n - 1);
    }
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            swap(arr, left, right);
            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 7, 5, 0};
        nextPermutation(arr);
        System.out.println(Arrays.toString(arr));
    }
}

