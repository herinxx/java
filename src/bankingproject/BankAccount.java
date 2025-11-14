package bankingproject;

 class BankAccount {
	 private String accountHolder;
	 private double bankBalance;
	 
	 public BankAccount(String accountHolder,double bankBalance) {
		 this.accountHolder=accountHolder;
		 this.bankBalance=bankBalance;
	 }
	 public String getAccountHolder() {
		 return accountHolder;
	 }
	 public void setAccountHolder(String accountHolder) {
		 this.accountHolder=accountHolder;
		 
	 }
	 public double getBankBalance() {
		 return bankBalance;
	 }
	 public void setBankBalance(double bankBalance) {
		 this.bankBalance=bankBalance;
	 }
	 public void displayAccountDetails() {
		 System.out.println("Account Holder: " + accountHolder);
	        System.out.println("Balance: " + bankBalance);
	 }
}
