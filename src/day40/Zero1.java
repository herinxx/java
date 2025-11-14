package day40;
import java.util.Scanner;
public class Zero1 {
	public static void main(String[] args) {
		
	
	System.out.println("Shifting Zero to right");
	int z=0;
	int arr1[]= {4,0,0,4,5,0,1,0};
	int arr2[]=new int[arr1.length];
	for(int i=0;i<arr1.length;i++)
	{
		if(arr1[i]!=0)
		{
			arr2[z]=arr1[i];
			z++;
			
		}
		
		
	}
	for(int i=0;i<arr1.length;i++)
	{
		System.out.print( arr2[i] + " ");
	}
	
	}
	
}
