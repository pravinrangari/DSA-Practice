package StringProgram;
import java.util.Arrays;
//Approach:Sorting Based Anagram Check
public class Anagramchecking {

    static boolean areAnagram(String s1, String s2) {   //Ye ek method hai jo check karega ki dono strings anagram hain ya nahi.
        if (s1.length() != s2.length()) {  //Length Check  //Anagram hone ke liye dono strings ki length same honi chahiye.
            return false;  //Length alag hai.// false return kar denge.
        }
       //Convert String to Character Array
        char[] a = s1.toCharArray();  //
        char[] b = s2.toCharArray();  //

        Arrays.sort(a);  //Sort First Array //Before:['g','e','e','k','s'] //After sorting:['e','e','g','k','s']
        Arrays.sort(b);  //Sort Second Array   after :['e','e','g','k','s']

        return Arrays.equals(a, b);  //Compare Both Arrays //Check karta hai ki dono arrays exactly same hain ya nahi.
    }

    public static void main(String[] args) {
        String s1 = "geeks"; //Input Strings
        String s2 = "kseeg"; //Do strings create ki.

        System.out.println(areAnagram(s1, s2)); //Ye call karega: //areAnagram("geeks", "kseeg") //Method return karega: true
    }
}

//Check if two Strings are Anagrams of each other
//Given two non-empty strings s1 and s2 of lowercase letters, 
//determine if they are anagrams — i.e., if they contain the same characters with the same frequencies.
//Examples:
//Input: s1 = “geeks”  s2 = “kseeg”
//Output: true
//Explanation: Both the string have same characters with same frequency. So, they are anagrams.
//Letters:
//Anagram example
// l i s t e n
// s i l e n t