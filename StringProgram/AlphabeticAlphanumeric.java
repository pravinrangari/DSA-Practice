//Find count of Alphabetic and Alphanumeric strings from given Array of Strings
//Given an array of strings arr[] of size N. Each of the strings contains lowercase English letters or numbers only. The task is to find the frequency of alphabetic and alphanumeric strings in the array.
//Note: If any string has atleast one number in it, the string is an alphanumeric string.
//Examples:
//Input: arr[] = {"abcd", "mak87s", "abcd", "kakjdj", "laojs7s6"}
//Output: 3 2
//"abcd": 2
//"kakjdj": 1
//"mak87s": 1
//"laojs7s6": 1
//Explanation: From the given input the strings which have only alphabets are
//"abcd", "kakjdj" and the remaining strings contains numbers. So 3 alphabetic and two alphanumeric strings in total.
//These two strings have frequency of 2 and 1 and the other two strings have frequency of 1 each.
//Approach: The approach to solving this problem is based upon hashing technique. Follow the steps mentioned below to solve the problem.
//Take a hash map function to count the frequency
//Now iterate a from 0 to N-1 and then store

package StringProgram;
import java.util.*;

public class AlphabeticAlphanumeric {
	
  // Function to find frequency
	static void find_freq(String v[], int n) {  //static → object banane ki zarurat nahi // void → kuch return nahi karega //find_freq → function ka naam
	                      //String v[] → string array input //int n → array ka size
	
	//mp1 mp2 two hashmap //mp1-alphabetic mp2-alphanumeric  string ki frequency store karega 
	Map<String, Integer> mp1 = new HashMap<String, Integer>();  // Take an hash map function //to count frequency
    Map<String, Integer> mp2 = new HashMap<String, Integer>(); 
    
    int count1 = 0, count2 = 0;  //alphabetic aur alphanumeric ki total count
    Boolean flag; //flag variable - ye check karega ki current string alphabetic hai ya nahi
    
    //outer loop
    for (int i = 0; i < n; i++)  //Array ke har element par loop chalega.
    {
    	flag = true; //Maan lete hain ki string alphabetic hai.//Baad mein digits milenge to false kar denge.
    {
    //Inner loop
    for (int j = 0; j < v[i].length(); j++) //Current string ke har character ko check karega.
    
    {
    	// Check whether the string has numbers or not
    	//Digit Check
    	if (v[i].charAt(j) >= '0' //charAt(j) String ka j-th character nikalta hai. ex."mak87s"
        && v[i].charAt(j) <= '9') //Check karta hai ki character digit hai ya nahi. ex.8 7 3
    	{
    	flag = false;  //Agar Digit Mil Gaya ,flag = false- String alphabetic nahi hai.
    	break; //Loop se bahar aa jao.
    	}
    }
    	
       // For alphabetic string
    	 if (flag) {      //Agar digit nahi mila. abcd
    	        count1++;  //Alphabetic string count badhao.
    	        if (mp1.containsKey(v[i]))  //Check karta hai ki string pehle se map mein hai ya nahi.
    	        {
    	          mp1.put(v[i], mp1.get(v[i]) + 1);  //Already Exists //Frequency 1 badha do.
    	        }
    	        else
    	        {
    	          mp1.put(v[i], 1);  //New String //map mein add karo
    	        }
    	      }
    	 
       //For alphanumeric string
    	  else {     //Agar digit mila tha.
    	        count2++;  //Count Increase
    	        if (mp2.containsKey(v[i]))  //Check Exists ,String pehle se map mein hai ya nahi.
    	        {
    	          mp2.put(v[i], mp2.get(v[i]) + 1);  //Frequency increase.
    	        }
    	        else
    	        {
    	          mp2.put(v[i], 1);  //New map mein add
    	        }
    	      }
    	    }
    	    System.out.println(count1 + " " + count2);  //Total Counts Print
    	    
    	   //Alphabetic Frequencies Print
    	    for (Map.Entry<String, Integer> entry : mp1.entrySet())  //Map ke har key-value pair ko traverse karta hai.
    	    {
    	      System.out.println(entry.getKey() + ":" + entry.getValue()); // output-abcd:2 ,kakjdj:1
    	    }
    	    
          //Alphanumeric Frequencies Print
    	   for (Map.Entry<String, Integer> entry : mp2.entrySet())  //mak87s -> 1 //laojs7s6 -> 1
    		   System.out.println(entry.getKey() + ":" + entry.getValue());   //  Output - mak87s:1 laojs7s6:1
    	 
	}
} 
    	   public static void main(String[] args) {
    	   int N = 5; //Array size.
    	    String arr[] = { "abcd", "mak87s", "abcd",  //array //Input data 
    	                    "kakjdj", "laojs7s6" };

    	    // Function call
    	    find_freq(arr, N);  //control function ke paas chala jata hai.
    	  }
    	}
    	   
    		
	  
	
	


