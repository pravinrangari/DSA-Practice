//Count substrings with k distinct characters
//Given a string s consisting of only lowercase English letters and an integer k, 
//count the total number of substrings (not necessarily distinct) of s that contain exactly k distinct characters.
//Examples: Input: s = "abc", k = 2 Output: 2
//Explanation: Possible substrings are ["ab", "bc"]
//approach- brute force

package StringProgram;
public class CountNumberSubstring {
    static int countSubstr(String s, int k) { //Ye method count return karega.s = input string k = required distinct characters
        int n = s.length();  //Length Store
        int ans = 0; //Final count store karega.
        for (int i = 0; i < n; i++) {
            // array to check if a character 
            // is present in substring i..j 
            boolean[] map = new boolean[26]; //26 lowercase letters ke liye array. Sab values initially false.
            int distinctCnt = 0; //Distinct Count Current substring me kitne unique characters hain.
            for (int j = i; j < n; j++) {  //Inner Loop i se start karke aage substring badhate jayenge.
                // if new character is present,
                // increment distinct count.
                if (!map[s.charAt(j) - 'a']) {  //Check New Character
                    map[s.charAt(j) - 'a'] = true;  //Mark Present Character ko visited mark kar diya.
                    distinctCnt++;
                }
                // if distinct count is equal to k.
             if (distinctCnt == k) ans++; //Check Exactly K Distinct Agar current substring me exactly k distinct characters hain: count increase
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String s = "abc";
        int k = 2;
        System.out.println(countSubstr(s, k));
    }
}



