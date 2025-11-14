package day40;
import java.util.*;
public class FrquencyCount {
	public static void main(String[] args) {
		int arr1[]= {1,1,5,3,2,2,3,1,3};
		Arrays.sort(arr1);
		int count=1;
		int z=0;
		for(int i=0;i<arr1.length;i++)
		{
			count=1;
			if(z==arr1[i])
			{
				continue;
			}
			for(int j=i+1;j<arr1.length;j++)
			{
				if(arr1[i]==arr1[j])
				{
					count++;
				}
				
			}
			z=arr1[i];
			
			
			System.out.println(arr1[i]+ " " + " occurs " + count + " times ");
		}
	}

}
