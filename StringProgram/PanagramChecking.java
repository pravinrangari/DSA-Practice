package StringProgram;
//Approach:Set / Boolean Array Approach.
public class PanagramChecking {
	
	    static boolean isPangram(String s) {
           boolean[] present = new boolean[26]; // boolean array kya hai?
	        s = s.toLowerCase();   //STEP 2: lowercase convert
           for (int i = 0; i < s.length(); i++) {   //har character ko check karna
	            char ch = s.charAt(i);       //character nikalna
	            if (ch >= 'a' && ch <= 'z') {   //check alphabet hai ya nahi //Sirf letters consider kar rahe hain  spaces, dots ignore 	
	                present[ch - 'a'] = true;   //index calculation (IMPORTANT)
	            }
	        }
	        for (int i = 0; i < 26; i++) {   //final check loop //sab letters check kar rahe hain
	            if (!present[i]) {     //Agar koi missing hua:
	                return false;      //koi letter missing hai → panagram nahi hai
	            }
	        }
	       return true; //all present //a-z sab mil gaye
	    }
	    public static void main(String[] args) {
	        String s = "The quick brown fox jumps over the lazy dog";
	        System.out.println(isPangram(s));  //ye ek method call (function call) hai.
	    }                                //(isPangram(s):p Hum isPangram function ko bula rahe hain  Aur usko input de rahe hain s
	}
//Check if given String is Pangram or not
//Given a string s, check if it is Pangram or not. 
//A pangram is a sentence containing all letters of the English Alphabet.
//Examples: 
//Input: s = "The quick brown fox jumps over the lazy dog" 
//Output: true
//Explanation: The input string contains all characters from 'a' to 'z'.