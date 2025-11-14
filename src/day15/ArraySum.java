package day15;

public class ArraySum {
	static int findSum(int a[])
	{
		int sum=0;
		
		
		for(int i=0;i<a.length;i++)
		{
			sum=sum+a[i];
		}
		return sum;
	}

	public static void main(String[] args) {
		int ans=findSum(new int[] {22,33,44});
		System.out.println(ans);
	}

}
