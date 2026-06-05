public class BankAccount{


    private String accountHolderName;
    private String accountNumber;
    private double balance;

    // Creates a new bank account
    public BankAccount(String name, String accountNumber, double initialDeposit){
        this.accountHolderName = name;
        this.accountNumber = accountNumber;
        this.balance = initialDeposit;
    }
    
    // deposit money into account
    public void deposit(double amount) throws Exception{
        if(amount <= 0){
            throw new Exception("Deposit amount must be greater than 0");
        }
        balance += amount;
        System.out.println("✓ Rs." + amount + " deposited successfully.");
        System.out.println("New balance: Rs." + balance);
    }

    // withdraw money from account
    public void withdraw(double amount) throws Exception{
        if(amount <= 0){
            throw new Exception("Withdrawal amount must be greater than 0");
        }
        if(amount > balance){
            throw new Exception("Insufficient balance! Available: Rs." + balance);
        }
        balance -= amount;
        System.out.println("✓ Rs." + amount + " withdrawn successfully.");
        System.out.println("Remaining balance: Rs." + balance);
    }

    // transfer money to another account
    public void transfer(BankAccount targetAccount, double amount) throws Exception{
        System.out.println("\nTransferring Rs." + amount + " to " + targetAccount.accountHolderName + "...");
        this.withdraw(amount);
        targetAccount.deposit(amount);
        System.out.println("✓ Transfer complete!");
    }

    // shows account details
    public void displayAccountInfo(){
        System.out.println("-------------------------");
        System.out.println("Account Holder : " + accountHolderName);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance        : " + balance);
        System.out.println("-------------------------");
    }

    public double getBalance() { return balance; }
    public String getName() { return accountHolderName; }
    public String getAccountNumber() { return accountNumber; }

}