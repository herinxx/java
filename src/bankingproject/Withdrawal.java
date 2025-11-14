package bankingproject;

class Withdrawal extends Transcation {
    private double amount;

    public Withdrawal(BankAccount account, double amount) {
        super(account);
        this.amount = amount;
    }

    @Override
    public void performTranscation() {
        if (account.getBankBalance() >= amount) {
            account.setBankBalance(account.getBankBalance() - amount);
            System.out.println("Withdrew " + amount + ". New balance: " + account.getBankBalance());
        } else {
            System.out.println("Insufficient funds for withdrawal.");
        }
    }
}
