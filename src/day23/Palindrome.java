package day23;
import java.util.*;

public class Palindrome {
	public static void main(String[] args) {
		String s1="madam";
		String r="";
		for(int i=0;i<s1.length();i++)
		{
			r=s1.charAt(i)+r;
		}
		System.out.println("r="+r);
		if(r.equals(s1))
		{
			System.out.println("yes,palindrome");
		}
		else
		{
		
			System.out.println("No,palindrome"); 
				
		}	
		
	}
	

}
