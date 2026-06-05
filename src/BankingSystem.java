import java.util.Scanner;
import java.util.ArrayList;

public class BankingSystem{

    // ArrayList to hold all bank accounts
    static ArrayList<BankAccount> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args){
        System.out.println("--------------------------------------");
        System.out.println("    WELCOME TO JAVA BANKING SYSTEM    ");
        System.out.println("--------------------------------------");

        // 2 demo accounts
        accounts.add(new BankAccount("Rahul Sharma", "ACC001", 10000));
        accounts.add(new BankAccount("Priya Singh", "ACC002", 6000));

        while(true){
            System.out.println("\n---------- MAIN MENU ----------");
            System.out.println("1. View All Accounts");
            System.out.println("2. Create New Accounts");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Money");
            System.out.println("6. Check Balance");
            System.out.println("7. Exit");
            System.out.print("Enter choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1: viewAllAccounts(); break;
                case 2: createAccount(); break;
                case 3: depositMoney(); break;
                case 4: withdrawMoney(); break;
                case 5: transferMoney(); break;
                case 6: checkBalance(); break;
                case 7:
                    System.out.println("Thank you for using Java Banking System!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please enter 1-7.");
            }
        }
    }

    // shows all accounts
    static void viewAllAccounts(){
        System.out.println("\n--- ALL ACCOUNTS ---");
        for(BankAccount acc : accounts){
            acc.displayAccountInfo();
        }
    }

    // creates a new account
    static void createAccount(){
        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();
        System.out.print("Enter initial deposit: Rs. ");
        double deposit = sc.nextDouble();
        sc.nextLine();

        // account number generation
        String accNo = "ACC00" + (accounts.size() + 1);
        accounts.add(new BankAccount(name, accNo, deposit));
        System.out.println("✓ Account created! Account Number: " + accNo);
    }

    // find an account by account number
    static BankAccount findAccount(String accNo){
        for(BankAccount acc : accounts){
            if(acc.getAccountNumber().equals(accNo)){
                return acc;
            }
        }
        return null;
    }

    static void depositMoney(){
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        BankAccount acc = findAccount(accNo);

        if(acc == null){
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter deposit amount: Rs. ");
        double amount = sc.nextDouble();
        sc.nextLine();

        try{
            acc.deposit(amount);
        }catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void withdrawMoney(){
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        BankAccount acc = findAccount(accNo);

        if(acc == null) {System.out.println("Account not found!"); return;}

        System.out.print("Enter withdrawal amount: Rs.");
        double amount = sc.nextDouble();
        sc.nextLine();

        try{
            acc.withdraw(amount);
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void transferMoney(){
        System.out.print("Enter your account number: ");
        String fromAccNo = sc.nextLine();
        System.out.print("Enter recipient account number: ");
        String toAccNo = sc.nextLine();

        BankAccount from = findAccount(fromAccNo);
        BankAccount to = findAccount(toAccNo);

        if(from == null || to == null){
            System.out.println("One or both accounts not found!");
            return;
        }

        System.out.print("Enter transfer amount: Rs.");
        double amount = sc.nextDouble();
        sc.nextLine();

        try{
            from.transfer(to, amount);
        }catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void checkBalance(){
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        BankAccount acc = findAccount(accNo);

        if(acc == null){
            System.out.println("Account not found!");
            return;
        }
        System.out.println("Balance for " + acc.getName() + ": Rs." + acc.getBalance());
    }
}