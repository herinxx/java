package day27;
class Amithab1{
	private int pri_PIN=1234;
	protected float bankBal=9999;
	public String pub_address="MUMBAI";
	public int getPri_PIN() {
		return pri_PIN;
	}
	public void setPri_PIN(int pri_PIN) {
		this.pri_PIN=pri_PIN;
	}
	public float getBankBal() {
		return bankBal;
	}
	public void setBankBal( float bankBal ) {
		this.bankBal=bankBal;
	}
}
class C extends Amithab1{
		public int RIO=108;
		public int getRIO() {
			return RIO;
		}
}
class Amar1 extends Amithab1 {
}
public class Inheritance2 {
	public static void main(String[] args) {
		Amithab1 s=new Amar1();
		System.out.println(s.pub_address);
		System.out.println(s.getBankBal());
		s.setBankBal(500000);
		System.out.println(s.getBankBal());
		Amithab1 s1=new C();
		int s3=((C)s1).getRIO();
		System.out.println(s3);
	}
}



