package day23;

import java.util.Arrays;

public class CompareTo {
	/*public static void main(String[] args) {
		String s1="apple";
		String s2="banana";
		if(s1.compareTo(s2)>0)
		{
			System.out.println(s2);
			System.out.println(s1);
		}
		else
		{
			System.out.println(s1);
			System.out.println(s2);
		}
	}*/
	public static void main(String[] args) {
		String s1="apple";
		String s2="Banana";
		String s3="baby";
		String s4="you";
		String s[]= {s1,s2,s3,s4};
		Arrays.sort(s);
		for(String t:s)
		{
			System.out.println(t);
		}
	}

}
