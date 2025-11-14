package day15;

public class BinarySearch {
	static int binarySearch(int a[],int x)
	{
		int mid=0;
		
		int left=0;
		int right=a.length-1;
		while( left<=right)
		{
			mid=(left+right)/2;
			
		if(a[mid]==x)
		{
			return mid;
		}
		if(a[mid]<x)
		{
			left=mid+1;
		}
		else
		{
			right=mid-1;
		}
		}
		return -1;
		
	}
	public static void main(String args[]) {
		int ans=binarySearch (new int[]{11,22,33,44,55,66,77},53);
		System.out.println(ans);
		if(ans==-1)
		{
			System.out.println("not found");
		}
		else
		{
			System.out.println("found");
		}
	}
	
}
