package day27;
class Amithab{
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
class Amar extends Amithab {

public class Inheritance {
	public static void main(String[] args) {
		Amithab s=new Amar();
		System.out.println(s.pub_address);
		System.out.println(s.getBankBal());
		s.setBankBal(500000);
		System.out.println(s.getBankBal());
		
	}
}
}
