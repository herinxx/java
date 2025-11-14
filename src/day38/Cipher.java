package day38;

import java.util.Scanner;

public class Cipher {
	public static void main(String[] args) {
		String w="abcdefghijklmnopqrstuvwxyz";
		String z="kptvwxyzabcdefghijlmnoqrsu";
		Scanner s=new Scanner(System.in);
		String m=s.next();
		char arr[]=w.toCharArray();
		char arr1[]=z.toCharArray();
		char arr2[]=m.toCharArray();
		
		for(int i=0;i<arr2.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				if(arr2[i]==arr[j])
				{
					System.out.print(arr1[j]);
				}
			}
		}
	}

}
