package day23;

public class PalindromeCompareTo {
	public static void main(String[] args) {
		String s1="madam";
		String s2="madam";
		String r="";
		for(int i=0;i<s1.length();i++)
		{
			r=s1.charAt(i)+r;
		}
		System.out.println("r="+r);
		if(r.compareTo(s1)==0)
		{
			System.out.println("yes,palindrome");
		}
		else
		{
		
			System.out.println("No,palindrome"); 
				
		}	
		
	}
	

}



