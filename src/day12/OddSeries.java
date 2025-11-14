package day12;

import java.util.Scanner;

public class OddSeries {
	static void oddSeries(int n)
	{
		int count=0;
		int i=0;
		while(count<n)
		{
			
			
			if(i%2!=0)
			{
				
				count++;
				System.out.println(i);
			}
			i++;
			
		}
		
		}
	
		
		
	
	public static void main(String[] args) {
		
	Scanner s=new Scanner(System.in);
	int m=s.nextInt();
	oddSeries(m);
	

	}

}
