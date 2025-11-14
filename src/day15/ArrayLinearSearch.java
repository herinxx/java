package day15;

public class ArrayLinearSearch {
	static int linearSearch(int a[],int x)
	{
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==x)
			{
				return a[i];
			}
		}
		return -1;
	}
	

	public static void main(String[] args) {
		
		int ans=linearSearch(new int[] {22,33,44},33);
		System.out.println(ans);
	}

}
