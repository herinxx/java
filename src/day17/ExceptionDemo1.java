package day17;

public class ExceptionDemo1 {
	public static void main(String[] args) {
	int a=10/2;
	System.out.println("a ="+a);
	int b=0;
	try {
		b=10/0;
	}
	catch(Exception e)
	{
		System.out.println("inside the catch block");
		e.printStackTrace();
		
	}
	System.out.println("b ="+b);
	System.out.println("main ends -- normal termination");
}
}
