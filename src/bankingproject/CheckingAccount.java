package bankingproject;

 class CheckingAccount extends BankAccount {
	 private double overDraftLimit;
	 
public CheckingAccount(String accountHolder,double bankBalance,double overDraftLimit) {
	super(accountHolder,bankBalance);
	this.overDraftLimit=overDraftLimit;
}
public void CheckDraft() {
	 if (getBankBalance() < 0) {
         System.out.println("Warning: Overdraft exceeded by " + Math.abs(getBankBalance()));
     } else {
         System.out.println("No overdraft.");
     }
}
@Override
public void displayAccountDetails() {
	super.displayAccountDetails();
	System.out.println("Overdraft Limit: " + overDraftLimit);
	
}
}