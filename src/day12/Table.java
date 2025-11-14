package day12;

public class Table {
	static void table(int n)
	{
		for(int i=1;i<=10;i++)
		{
			int m=n*i;
			System.out.println(n+"*"+i+"="+m);
		}
	}
	public static void main(String[] args) {
		
		table(5);
	}

}
