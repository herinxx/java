package day21;

public class CharClassDemo {
public static void main(String[] args) {
	String s="VELtech";
	char c[]=s.toCharArray();
	int uc=0;
	int lc=0;
	for(char t:c) {
		if(Character.isUpperCase(t))
			uc++;
		if(Character.isLowerCase(t))
			lc++;
	}
	System.out.println("uc="+uc);
	System.out.println("lc="+lc);
}
}
