package day26;

public class OverLoad1 {
	 static int add(int x, int y,int z) {
		 return z+y+z;
	 }
	 static int add(int x,int y) {
		 return x+y;
	 }
	 public static void main(String[] args) {
		int ans=add(1,2,3);
		System.out.println(ans);
		 ans=add(1,2);
		System.out.println(ans);
		
	}
}
