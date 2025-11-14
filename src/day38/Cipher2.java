package day38;

import java.util.Scanner;

public class Cipher2 {
	public static void main(String[] args) {
		String w="0123456789";
		String z="9876543210";
		
		Scanner s=new Scanner(System.in);
		int m=s.nextInt();
		char arr[]=w.toCharArray();
		char arr1[]=z.toCharArray();
		
		if( m>1000000 && m<0)
		{
			System.out.println("Wrong Answer");
		}
		else
		{
			String m1=Integer.toString(m);
			char arr2[]=m1.toCharArray();
		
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
	}





