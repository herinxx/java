package day39;
import java.util.*;
public class GreaterElement {
	public static void main(String[] args) {
		int arr[]= {7,4,8,2,9};
		int count=1;
		for(int i=1;i<arr.length;i++)
		{
			for(int j=i-1;j>=0;j--)
			{
				if(arr[i]>arr[j])
				{
					count++;
					break;
				}
			}
		}
		System.out.print(count);
		
	}

}
