//Isomorphic Strings Check
//Given two strings s1 and s2 of equal length, consisting only of lowercase English letters, determine if they are isomorphic.
//Two strings are isomorphic if characters in s1 can be replaced to get s2 such that:
//Each character in s1 maps to a unique character in s2
//The mapping is consistent throughout the string
//The order of characters is preserved.
//Examples:Input: s1 = "aab", s2 = "xxy"
//Output: true
//Explanation: Each character in s1 can be consistently mapped to a unique character in s2 (a → x, b → y).

//Approach: Two HashMaps

package StringProgram;
	import java.util.*;

	public class IsomorphicString {
	    public static boolean isIsomorphic(String s, String t) {
	        if (s.length() != t.length()) return false;
	        HashMap<Character, Character> mapST = new HashMap<>();
	        HashMap<Character, Character> mapTS = new HashMap<>();

	        for (int i = 0; i < s.length(); i++) {
	            char c1 = s.charAt(i);
	            char c2 = t.charAt(i);
	            // check s -> t mapping
	            if (mapST.containsKey(c1)) {                  //already mapped hai
	                if (mapST.get(c1) != c2) return false;          //
	            } else {
	                mapST.put(c1, c2);       //pehle mapping nahi thi //new mapping store kar do: //e → a
	            }
	            // check t -> s mapping
	            if (mapTS.containsKey(c2)) {       //t → s check (reverse mapping)
	                if (mapTS.get(c2) != c1) return false;    //conflict
	            } else { 
	                mapTS.put(c2, c1);            //new mapping
	            }
	        }
	        return true;
	    }
	    public static void main(String[] args) {
	        System.out.println(isIsomorphic("egg", "add")); // true
	        System.out.println(isIsomorphic("foo", "bar")); // false
	    }
	}

	
