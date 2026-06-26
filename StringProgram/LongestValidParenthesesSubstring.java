//Longest Valid Parentheses Substring
//Given a string s consisting of opening and closing parenthesis '(' and ')', 
//find the length of the longest valid parenthesis substring.
//A valid parenthesis substring is one where every opening bracket '(' has a corresponding closing bracket ')' in the correct order.
//Examples: Input: s = "())" ,Output: 2
//Explanation: The longest valid parentheses substring is "()".
//Approach :Stack approach

package StringProgram;
import java.util.*;

 public class LongestValidParenthesesSubstring {
   public static int longestValidParentheses(String s) {
	  Stack<Integer> stack = new Stack<>();  //Create a Stack
	    // Base index
	      stack.push(-1); //Push -1
	      int maxLength = 0;  //Variable for Maximum Length
	      for (int i = 0; i < s.length(); i++) {  //Loop through every character in the string.
	      if (s.charAt(i) == '(') {  //Check whether the current character is an opening parenthesis.
	      stack.push(i); //Store its index in the stack. //Example:s = "(()",At index 0:stack = [-1, 0]
	      //At index 1:stack = [-1, 0, 1]
	      } else {
	      stack.pop();  //Remove one element from the stack. //This represents matching the current ')' with a previous '('. 
	      //stack = [-1, 0] //After pop:stack = [-1]
	      if (stack.isEmpty()) {   //After removing a matching index from the stack, check whether the stack became empty.
	      stack.push(i);  //Store the current index as a new base position. //i = 2
	      } else {
	      maxLength = Math.max(maxLength, i - stack.peek());  //stack.peek() //Returns the top element without removing it.
	      //Example:stack = [-1],stack.peek() = -1
	      //Update Maximum
	      //Math.max(maxLength, length)
	      //Suppose:maxLength = 0,length = 2
	      //then - Math.max(0,2)
	      //returns:2 so maxLength = 2
	            }
	          }
	        }
	      return maxLength; //After the loop finishes, return the longest valid parentheses length found.
	    }
	    public static void main(String[] args) {
	       String s = "())";  //Creates the input string.
	       System.out.println(longestValidParentheses(s)); // Output: 2
	    }
	}


