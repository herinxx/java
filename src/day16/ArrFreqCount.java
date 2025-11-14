package day16;
public class ArrFreqCount {
	static void printFreqCount(int a[])
	{
		int fc=0;
		for(int i=0;i<a.length;i++)
		{
			int x=a[i];
			for(int j=0;j<a.length;j++)
			{if(x==a[j])
				fc++;
				
			}
			if(fc>0) {
				int count=fc;
				
			System.out.println(x+" occurs "+count +"times");
			count--;
			fc=0;
			
		}
		}
			
	}
	public static void main(String[] args) {
		
		int a[]= {1,2,3,1,2,4,3,3,5,5,6,};
		java.util.Arrays.parallelSort(a);
		printFreqCount(a);
	}

}//runtime o(N^2)
