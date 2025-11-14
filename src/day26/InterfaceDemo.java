package day26;
interface Calc{
	int add(int x,int y);
	int sub(int x,int y);
	int mul(int x,int y);
	int div(int x,int y);
	
}
class CalcImpl implements Calc{

	@Override
	public int add(int x, int y) {
		
		return x+y;
	}

	@Override
	public int sub(int x, int y) {
		
		return x-y;
	}

	@Override
	public int mul(int x, int y) {
		
		return x*y;
	}

	@Override
	public int div(int x, int y) {
		
		return x/y;
	}
	
}
public class InterfaceDemo {
public static void main(String[] args) {
	Calc if1= new CalcImpl();
	System.out.println(if1.mul(100, 200));
}
}
