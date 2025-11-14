package day13;

public class SumOfDigit {
public static void main(String[] args) {
	

	int n=12345;
	System.out.println("Sum of digits =");
	int ans=0;
	while(n>0)
	{
		int r= n%10;
		n=n/10;
		ans=ans + r;
	}
	System.out.println(ans);
	}
}
