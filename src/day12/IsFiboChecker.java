package day12;

import java.util.Scanner;

public class IsFiboChecker {
	static boolean isFibo(int n)
	{
		
	
	int e1=5*(n*n)+4;
	int e2=5*(n*n)-4;
	
	int ans1=(int)Math.sqrt(e1);
	if(ans1*ans1==e1)
		return true;
	int ans2=(int)Math.sqrt(e2);
	if(ans2*ans2==e2)
		return true;
	else
		return false;
	}
	public static void main(String[] args) {
		
	Scanner s=new Scanner(System.in);
	int number=s.nextInt();
	boolean result= isFibo(number);
	System.out.println(result);
	
	

}
} 
