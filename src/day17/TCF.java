package day17;

public class TCF {
public static void main(String[] args) {
	try
	{
		System.out.println("trying ");
		System.out.println(10/0);
		
	}
	catch(Exception e)
	{
		System.out.println("catch -- if exception ");
		
	}
	finally
	{
		System.out.println("always exceuted");
	}
}
}
