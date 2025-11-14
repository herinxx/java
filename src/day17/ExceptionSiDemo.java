package day17;

public class ExceptionSiDemo {
	public static void main(String[] args) {
		try
		{
		String s="bala";
		System.out.println(s.length());
		System.out.println(s.charAt(0));
		System.out.println(s.charAt(1));
		System.out.println(s.charAt(2));
		System.out.println(s.charAt(10));
		}
		catch(Exception e)
		{
			e.printStackTrace();
		System.out.println("main ends == normal termination");
}
	}
}
