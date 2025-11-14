package day23;

public class AsciiSum {
	
	
		  public static void main(String[] args)
		  {
		    String s = "Pooja";
		    int sum=0;
		    for(int i=0; i<s.length(); i++)
		    {
		      char w = s.charAt(i);
		      sum = sum+ w;
		      
		    }
		    System.out.println("ASCII of " + s + "=" + sum);
		  }
		}
	


