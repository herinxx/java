package day38;

public class MinChar {
	public static void main(String[] args) {
		String m="AABBBCCCC";
		int mincount=Integer.MAX_VALUE;
		char minchar=' ';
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
				
				
			}
			if(count<mincount)
			{
				mincount=count;
				minchar=arr[i];
				
			}
			count=1;
			
		}
		System.out.println(mincount);
		System.out.println(minchar);		
		
		
	}

}



