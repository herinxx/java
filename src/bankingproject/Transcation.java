package bankingproject;

abstract class Transcation {
	protected BankAccount account;
public Transcation(BankAccount account) {
	this.account=account;
}
public abstract void performTranscation();
}

