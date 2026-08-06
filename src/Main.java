import java.util.Scanner;
public class Main {


    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Bank BestBank = new Bank();
        boolean running = true;

        System.out.println("====================================");
        System.out.println("    WELCOME TO THE JAVA BANK SYSTEM  ");
        System.out.println("====================================");

        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Find Account");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1: {
                    System.out.println("\nSelect Account Type to Create:");
                    System.out.println("1. Standard Bank Account");
                    System.out.println("2. Savings Account");
                    System.out.print("Choice: ");
                    int accChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (accChoice != 1 && accChoice != 2) {
                        System.out.println("Invalid option! Please choose 1 or 2.");
                        break;
                    }

                    System.out.println("Enter account number: ");
                    int accountNumber = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Enter initial balance: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("Enter account holder's name: ");
                    String accountName = scanner.nextLine();

                    if (accChoice == 2) {
                        System.out.print("Enter Interest Rate (e.g., 0.05 for 5%): ");
                        double interestRate = scanner.nextDouble();
                        scanner.nextLine();
                        SavingsAccount newAccount = new SavingsAccount(accountNumber, accountName, amount, interestRate);
                        BestBank.addAccount(newAccount);}

                    else {BankAccount newAccount = new BankAccount(accountNumber, amount, accountName, "Normal");
                    BestBank.addAccount(newAccount);}
                    break;

                }

                case 2: {
                    System.out.println("Enter account number: ");
                    int accountNumber = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Enter deposit balance: ");
                    int depositAmount = scanner.nextInt();
                    scanner.nextLine();

                    BankAccount target = BestBank.findAccount(accountNumber);
                    if (target != null) {
                        target.deposit(depositAmount);
                    }
                    else System.out.println("Account not found");
                    break;
                }

                case 3: {
                    System.out.println("Enter account number: ");
                    int accountNumber = scanner.nextInt();
                    scanner.nextLine();
                    BankAccount target = BestBank.findAccount(accountNumber);

                    if(target != null) {
                    System.out.println("Enter withdraw quantity: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    try{
                        target.withdraw(amount);
                        System.out.println("Account withdrawn successfully!");
                    }
                    catch(InsufficientFundsException e){
                        System.out.println("Error: " + e.getMessage());
                        System.out.println("Shortfall amount: $ " + (amount - target.getBalance()));
                        System.out.println("Current Balance: $" + target.getBalance());
                    }
                    break;}
                    else {System.out.println("Account not found!");}
                    break;
                }

                case 4: {
                    System.out.println("Enter account number: ");
                    int accountNumber = scanner.nextInt();
                    scanner.nextLine();
                    BankAccount target = BestBank.findAccount(accountNumber);

                    if(target != null) {
                        target.displayAcc();
                    }
                    else {System.out.println("Account not found!");}
                    break;
                }
                case 5: {
                    if(BestBank != null) {
                        BestBank.displayAllAccounts();
                    }
                    else {System.out.println("Bank is account less");}
                    break;
                }
                case 6: {
                    running = false;
                    break;
                }

                default:
                    System.out.println("Invalid option! Please enter a number between 1 and 6.");


            }
        }




    }
//    BankAccount acc1 = new BankAccount(001, 500.00, "Daniel", "Debit");
//    acc1.deposit(500.00);
//
//    try{
//        acc1.withdraw(1001);
//        System.out.println("This line won't run if an exception was thrown above!");
//    }
//    catch(InsufficientFundsException e){
//        System.out.println("ERROR CATCHED: " + e.getMessage());
//        System.out.println("You need $" + e.getAmountNeeded() + " more to complete this transaction.");
//    }
//    finally{
//        System.out.println("Withdrawal attempt finished");
//
//    }
//
//
//
//    System.out.println("Rn ur balance is $" + acc1.getBalance());
//    System.out.println("The acc pertence a " + acc1.getAccountHolderName());
//    acc1.displayAcc();
//
//    System.out.println("_____________________");
//
//    SavingsAccount acc2 = new SavingsAccount(002, "Erwin", 0, 0.005);
//    acc2.deposit(100.00);
//    System.out.println("Saldo antes del interés: $" + acc2.getBalance());
//    acc2.addInterest();
//    System.out.println("Despies de interes: $" + acc2.getBalance());
//
//    System.out.println("_____________________");
//    acc2.displayAcc();
//
//        System.out.println("_____________________");
//
//
//        acc1.transfer(acc2, 100);
//
//        acc1.transfer(acc2, 1000);
//
//        acc2.transfer(acc1, 100);
//
//
//        System.out.println("_____________________");
//
//
//        Bank BoA = new Bank();
//
//        BoA.addAccount(acc1);
//        BoA.addAccount(acc2);
//
//        BoA.displayAllAccounts();
//
//        System.out.println("\n--- SEARCHING FOR 2 ---");
//        BankAccount found = BoA.findAccount(2);
//        if(found != null){
//            found.displayAcc();
//        }
//        else System.out.println("Account not found, try again!");
//
//
//
//    }
//
//
//
//

}
