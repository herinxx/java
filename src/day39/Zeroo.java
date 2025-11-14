package day39;
import java.util.*;
public class Zeroo {
	public static void main(String[] args) {
		int[] arr= {4,5,0,2,9,0,5,0};
		int arr1[]=new int[arr.length];
		int z=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]!=0)
			{
				arr1[z]=arr[i];
				z++;
			}
			
		}
		for(int j=0;j<arr.length;j++)
		{
			System.out.println(arr1[j]);
		}
		}

}
