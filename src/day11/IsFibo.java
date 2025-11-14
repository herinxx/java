package day11;

import java.util.Scanner;

public class IsFibo {
	static boolean isFibo(int n)
	{
		int a=0;
		int b=1;
		int c=0;
		int sum=0;
		for(int i=0;i<n;i++)
		{
			sum=a+b;
			a=b;
			b=sum;
			
			if(sum==n)
			{
				return true;
			}
			
			
		}
		return false;
		
		
		
		
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int number=s.nextInt();
		boolean result=isFibo(number);
		System.out.println(result);
		
				
	}

}
