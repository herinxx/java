package day12;

import java.util.Scanner;

public class SquareTable {
	static void squareTable(int n)
	{
		for(int i=1;i<n;i++) {
			System.out.println(i*i);
		
		}
	
		
	}
	
	public static void main(String[] args) {
		
	Scanner s=new Scanner(System.in);
	int m=s.nextInt();
	squareTable(m);
	

	}

}


