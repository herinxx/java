package day21;

public class SubString {
public static void main(String[] args) {
	String s="VelTech";
	int count=0;
	System.out.println("");
	for(int i=0;i<s.length();i++) {
		for(int j=i+1;j<=s.length();j++) {
			System.out.println(s.substring(i,j));
			count++;
		}
	}
	System.out.println(count+1);
	int n=s.length();
	System.out.println(n*(n+1)/2+1);
}
}
