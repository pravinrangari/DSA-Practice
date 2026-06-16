package Pattern;


public class palindrome {
	public static void main (String[]args) {
		String s="MAM";
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--)
			
		{
			//s= String.charaAt(i); 
			rev=rev+s.charAt(i); 
		}
		if(rev.equals(s))
			System.out.println("Given string is palindrome");
		else 
		System.out.println("Given String is not palindrome");	
		
		
		
	}


}