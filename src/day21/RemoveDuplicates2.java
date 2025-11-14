package day21;

public class RemoveDuplicates2 {
	
		static String getUniqueChars(String s) {
			String ans="";
			for(char t:s.toCharArray()) {
				if(ans.indexOf(t)<0)
					ans=ans+t;
			}
			return ans;
		}
	public static void main(String[] args) {
		String s="Veljjnduif";
		String ans=getUniqueChars(s);
		System.out.println(ans);

	}

}
