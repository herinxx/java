package day38;
import java.util.*;
public class MaxChar {
	public static void main(String[] args) {
		String m="ABCC";
		int maxcount=0;
		char maxchar=' ';
		int count=1;
		char arr[]=m.toCharArray();
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					count++;
				}
				if(count>maxcount)
				{
					maxcount=count;
					maxchar=arr[i];
					
				}
			}
			
		}
		System.out.println(maxcount);
		System.out.println(maxchar);		
		
		
	}

}
