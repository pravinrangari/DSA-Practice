package StringProgram;

public class DuplicateCharacter {
	
  public static void main (String[]args) {
	  String str="Programming";
	  char[]ch=str.toCharArray();
	  String temp="";
	  for(int i=0;i<str.length();i++) {
		  for(int j=i+1;j<str.length();j++) {
			  if(ch[i]==ch[j]) {
				  temp=temp+ch[i];
			  }
		  }
	  }
	  System.out.println("duplicate character:->"+temp);
  }

}
