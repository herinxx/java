package day27;

public class MatrixMul {
	public static void main(String[] args) {
		int a[][]=new int[3][3];
		int b[][]=new int[3][3];
		int c[][]=new int[3][3];
a=new int[][] {{1,2,3},{1,2,3},{1,2,3}};
b=new int[][] {{1,1,1},{1,1,1},{1,1,1}};
for(int i=0;i<a.length;i++)
{
	for(int j=0;j<a[i].length;j++)
	{
		for(int k=0;k<a.length;k++)
		{
		c[i][j]+=a[i][k] * b[k][j];
	}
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


