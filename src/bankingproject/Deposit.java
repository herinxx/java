package bankingproject;

class Deposit extends Transcation {
    private double amount;

    public Deposit(BankAccount account, double amount) {
        super(account);
        this.amount = amount;
    }

    @Override
    public void performTranscation() {
        account.setBankBalance(account.getBankBalance() + amount);
        System.out.println("Deposited " + amount + ". New balance: " + account.getBankBalance());
    }
}
