//Add two binary strings
//Given two binary strings s1 and s2, the task is to return their sum.
//The input strings may contain leading zeros but the output string should not have any leading zeros.
//Example: Input: s1 = "1101", s2 = "111" ,Output: "10100"  
//Approach: Two Pointers + Carry Simulation (Manual Addition Approach)
package StringProgram;
public class AddBinaryString {

	    public static String addBinary(String a, String b) {
	        StringBuilder sb = new StringBuilder(); //
	        int i = a.length() - 1;   //i aur j last index se start karte hain (right side)
	        int j = b.length() - 1;
	        int carry = 0;      //carry store karega jab 1+1 ho ya overflow ho
	        while (i >= 0 || j >= 0 || carry == 1) {   //Loop condition //loop tab tak chalega jab tak://a aur b ke digits bache ho
	            int sum = carry;  //start sum with carry
	            if (i >= 0) {
	                sum += a.charAt(i) - '0';  //a ka digit add karo //string char ko number mein convert karte hain: //'1' - '0' = 1
	                i--;
	            }
	            if (j >= 0) {            //b ka digit add karo
	                sum += b.charAt(j) - '0';
	                j--;
	            }
	            sb.append(sum % 2);   // current bit
	            carry = sum / 2;      // next carry  //agar sum 2 ya 3 hua: //2 → carry 1 //3 → carry 1
	        }
	        return sb.reverse().toString(); //Reverse step //kyunki humne right se left build kiya tha
	    }
	    public static void main(String[] args) {
	        String a = "1010";
	        String b = "1011";
         System.out.println(addBinary(a, b)); // 10101
	    }
	}

