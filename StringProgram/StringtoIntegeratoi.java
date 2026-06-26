//String to Integer - Write your own atoi()
//Given a string s, convert it into integer format without utilizing any built-in functions. 
//Refer the below steps to know about atoi() function.
//Examples:Input: s = "-123",Output: -123
//Skip any leading whitespaces.
//Check for a sign ('+' or '-'), default to positive if no sign is present.
//Read the integer by ignoring leading zeros until a non-digit character is encountered or end of the string is reached. If no digits are present, return 0.
//If the integer is greater than 231 – 1, then return 231 – 1 and if the integer is smaller than -231, then return -231.

package StringProgram;
public class StringtoIntegeratoi {
	    public static int myAtoi(String s) {
	        int i = 0, n = s.length();  //Initialize variables
	        // Skip leading spaces
	        while (i < n && s.charAt(i) == ' ') {   //i=0 → space → i=1,i=1 → space → i=2,i=2 → space → i=3,i=3 → '-'   → stop
	            i++;
	        }
	        // Sign handling
	        int sign = 1;
	        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {  //Default positive. //Ye check karta hai ki current character + ya - hai ya nahi.
	            if (s.charAt(i) == '-') {
	                sign = -1;
	            }
	            i++;
	        }
	        int result = 0;  //Result variable
	        while (i < n && Character.isDigit(s.charAt(i))) {
	            int digit = s.charAt(i) - '0';
	            // Overflow check
	            if (result > (Integer.MAX_VALUE - digit) / 10) {
	                return sign == 1
	                        ? Integer.MAX_VALUE
	                        : Integer.MIN_VALUE;
	            }
	            result = result * 10 + digit; //Isi line se string number banta hai.
	            i++;
	        }
	        return sign * result;
	    }
	    public static void main(String[] args) {
	        String s = "   -123abc";
	        int ans = myAtoi(s);
	        System.out.println(ans);
	    }
	}

//important test cases
//System.out.println(myAtoi("42"));              // 42
//System.out.println(myAtoi("   -42"));          // -42
//System.out.println(myAtoi("4193 with words")); // 4193
//System.out.println(myAtoi("words 987"));       // 0
//System.out.println(myAtoi("2147483648"));      // 2147483647