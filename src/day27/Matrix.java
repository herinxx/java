package day27;

public class Matrix {
	public static void main(String[] args) {
		int a[][]=new int[3][3];
		int b[][]=new int[3][3];
		int c[][]=new int[3][3];
a=new int[][] {{1,2,3},{2,2,2},{3,4,5}};
b=new int[][] {{2,2,2},{7,8,9},{1,1,1}};
for(int i=0;i<a.length;i++)
{
	for(int j=0;j<a[i].length;j++)
	{
		c[i][j]=a[i][j] +b[i][j];
	}
}
for(int i=0;i<a.length;i++)
{
	for(int j=0;j<a.length;j++)
	{
		System.out.print(c[i][j] +" ");
	}
System.out.println();
	}
}
}

