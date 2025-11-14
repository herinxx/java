package day16;

public class MaxSubArray {
	static int findMaxSubArraySum(int a[]) {
		int max=a[0];
		int x=a[0];
		for(int i=1;i<a.length;i++)
		{
			max=Math.max(a[i],max+a[i]);
			x=Math.max(max, x);
			System.out.println("max="+max);
			System.out.println("x="+x);
		}
		return x;
	}
	public static void main(String[] args) {
		int a[]= {11,22,33,-44,55};
		findMaxSubArraySum(a);
			}
	}



