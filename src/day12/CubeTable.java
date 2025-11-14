package day12;

import java.util.Scanner;

public class CubeTable {
	
		static void cubeTable(int n)
		{
			for(int i=1;i<=n;i++) {
				System.out.println(i*i*i);
			
			}
		
			
		}
		
		public static void main(String[] args) {
			
		Scanner s=new Scanner(System.in);
		int m=s.nextInt();
		cubeTable(m);
		

		}

	}

