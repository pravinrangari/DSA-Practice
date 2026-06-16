package logicalprogram;


public class palindrome {

	    public static void main(String[] args) {
	        String s = "MAM";
	        String rev = "";
	        for (int i = s.length() -1; i >=0; i--)
	        {
	            rev =rev+s.charAt(i);
	        }

	        if (rev.equals(s))
	            System.out.println("Given String is a Palindrome");
	        else
	            System.out.println("Given String is not a palindrome");
	    }
	}



