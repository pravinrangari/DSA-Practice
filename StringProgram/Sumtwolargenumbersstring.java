//Sum of two large numbers as Strings
//Given two numbers as strings. 
//The numbers may be very large (may not fit in long long int), the task is to find sum of these two numbers.
//Examples: 
//Input: s1 = "23", s2 = "25"
//Output: "48"
//Two Pointer approach

package StringProgram;
public class Sumtwolargenumbersstring {
  public static String addStrings(String s1, String s2) {  //Function Start
      StringBuilder sb = new StringBuilder(); //Result store karne ke liye fast string build karne ke liye
                   //sb ek object hai StringBuilder class ka
        int i = s1.length() - 1; //Pointers Setup  s1 = "23" → i = 1 (3 pe)         s2 = "25" → j = 1 (5 pe)
        int j = s2.length() - 1;
        int carry = 0;  //Extra value store karega jab sum > 9 ho
        while (i >= 0 || j >= 0 || carry > 0) {  //Loop tab tak chalega jab tak: digits bache ho carry bacha ho

            int sum = carry; //Har step pe pehle previous carry le liya
            if (i >= 0) {
                sum += s1.charAt(i) - '0';   //First number ka digit add
                i--;
            }
            if (j >= 0) {
                sum += s2.charAt(j) - '0';  //Second number ka digit add
                j--;
            }
            sb.append(sum % 10);  //Last digit store karo
            carry = sum / 10; //Carry update extra digit carry ban jata hai
        }
        return sb.reverse().toString(); //Reverse Step
    }
    public static void main(String[] args) {
        String s1 = "23";
        String s2 = "25";
        System.out.println(addStrings(s1, s2));
    }
}


