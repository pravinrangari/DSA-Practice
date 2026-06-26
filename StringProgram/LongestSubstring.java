//Longest Substring Without Repeating Characters
//Given a string s having lowercase characters, find the length of the longest substring without repeating characters. 
//Examples: Input: s = "geeksforgeeks" Output: 7 
//Explanation: The longest substrings without repeating characters are "eksforg” and "ksforge", with lengths of 7.

//Brute force approach

package StringProgram;
import java.util.HashSet;
  public class LongestSubstring {
    public static int longestUniqueSubstring(String s) {  //ye method longest substring ki length return karega.Input me ek string s milegi.
	 int maxLen = 0; //Longest substring ki maximum length store karne ke liye variable. initially 0 stored
	  for (int i = 0; i < s.length(); i++) {       //Outer loop.Har character se substring start karenge.
	   HashSet<Character> set = new HashSet<>();  //new starting index new hashset current substring ke unique characters store honge.
	      for (int j = i; j < s.length(); j++) { //Inner loop.  i se start karke aage ke characters check karenge. i=0 j=0 -> g j=1 -> e
	          if (set.contains(s.charAt(j))) {  //Check karte hain ki current character pehle se set me hai ya nahi.
	                break;
	                }
	                set.add(s.charAt(j)); //Agar character unique hai to set me add kar do.
	                maxLen = Math.max(maxLen, j - i + 1); //current substring length  Jo bada ho use maxLen me store karte hain.
	            }
	        }
	        return maxLen; //Sab substrings check karne ke baad maximum length return kar do.
	    }
	    public static void main(String[] args) {
	        String s = "geeksforgeeks";  //Input string create ki. 
	        System.out.println(longestUniqueSubstring(s)); //Method call kiya.Returned answer print kar diya.
	    }
	}

  