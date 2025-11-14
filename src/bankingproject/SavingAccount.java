package bankingproject;

 class SavingAccount extends BankAccount {
	 private double interestRate;
	 
public SavingAccount(String accountHolder,double bankBalance,double interestRate) {
	super(accountHolder,bankBalance);
	this.interestRate=interestRate;
}
public void applyInterest() {
	double interest=getBankBalance()*interestRate/100;
	setBankBalance(getBankBalance()+interest);
	System.out.println("Interest applied. New balance: " + getBankBalance());
	
}
@Override
public void displayAccountDetails() {
    super.displayAccountDetails();
    System.out.println("Interest Rate: " + interestRate + "%");
}
}

