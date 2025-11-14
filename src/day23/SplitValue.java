package day23;

public class SplitValue {
	public static void main(String[] args) {
		String s="VelTech";
		
		   for(int i=0;i<s.length()/2;i++)
		   {
			   System.out.print(s.charAt(i));
		        }  
		   System.out.println();
		   for(int j=s.length()/2;j<s.length();j++) {
			   System.out.print(s.charAt(j));
		   }
	}

}
