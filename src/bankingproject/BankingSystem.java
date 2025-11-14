package bankingproject;

public class BankingSystem {
    public static void main(String[] args) {
        
        BankAccount savings = new SavingAccount("Maheswari", 1000, 5);
        BankAccount checking = new CheckingAccount("Bala", 500, 200);

     
        Transcation deposit1 = new Deposit(savings, 200);
        Transcation withdrawal1 = new Withdrawal(checking, 100);

       
        deposit1.performTranscation();    
        withdrawal1.performTranscation(); 

        
        savings.displayAccountDetails();
        checking.displayAccountDetails();
    }
}
