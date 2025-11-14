package day21;

import java.util.HashSet;
import java.util.Arrays;



public class RemoveDuplicates {
	static String getUniqueChars(String s) {
		HashSet set1=new HashSet();
		for(char t:s.toCharArray()) {
			set1.add(t);
		}
	return set1.toString();
}
public static void main(String[] args) {
		String s="mmmmmmnnn";
		String ans=getUniqueChars(s);
		System.out.println(ans);
		System.out.println("Sort the answer");
		char c[]=ans.toCharArray();
		Arrays.parallelSort(c);
		String ans2= new String(c);
		ans2= ans2.trim();
		ans2=ans2.replace(",","");
		ans2=ans2.replace("]","");
		ans2=ans2.replace("[","");
		System.out.println(c);
		System.out.println(" C array"+c);
		System.out.println(ans2);

		
}
}
