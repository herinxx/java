package day12;

import java.util.Scanner;

public class EvenSeries {
	static void evenSeries(int n)
	{
		int count=0;
		int i=0;
		while(count<n)
		{
			
			
			if(i%2==0)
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
	evenSeries(m);
	

	}

}


