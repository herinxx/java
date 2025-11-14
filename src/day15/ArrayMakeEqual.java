package day15;

public class ArrayMakeEqual {
	static int makeEqual(int a[]) {
		int count=0;
		int min=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(min<a[i])
				min=a[i];
		}
		for(int i=0;i<a.length;i++)
		{
			int x=a[i];
			count=count+Math.abs(a[i]-min);
		}
		return count;
	}

	public static void main(String[] args) {
		
int ans=makeEqual(new int[] {10,20,30});
System.out.println(ans);
	}

}
