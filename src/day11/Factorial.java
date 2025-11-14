package day11;

public class Factorial {
	static long factorial(long n)
	{
		long ans=1;
		for(int i=1;i<=n;i++)
			ans = ans *i;
		return ans;
	}

	public static void main(String[] args) {
		long result= factorial(5);
		System.out.println(result);
		 result= factorial(6);
		System.out.println(result);
		result= factorial(7);
		System.out.println(result);
		result= factorial(8);
		System.out.println(result);
		result= factorial(10);
		System.out.println(result);
		result= factorial(20);
		System.out.println(result);
		
		
		
		

	}

}
