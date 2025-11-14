package day21;
import java.util.Arrays;

public class SortString {

	public static void main(String[] args) {
		String s="Welcome to Home";
		s=s.toLowerCase();
		s=s.trim();
		char c[]=s.toCharArray();
		for(char t:c)
			Arrays.parallelSort(c);
		System.out.println(c);
		

	}

}
