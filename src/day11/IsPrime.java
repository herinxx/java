package day11;


public class IsPrime {
	static boolean isPrime1(int n)
	{
		int count=0;
		
		for(int i=2;i<=Math.sqrt(n);i++)
		{
			
		
			if(n%i==0)
			{
				count=count+1;
				return false;
			}
			
		}
		return true;
		
	}

		
	
		public static void main(String args[])
		{
			
			boolean result= isPrime1(4);
			
		System.out.println(result);
			
		}

}
