public class BankAccount implements Transferable {

    private int accountNumber;
    private double balance;
    private String accountHolderName;
    private String accountType;

        ///CONSTRUCTOR
    public BankAccount(int accountNumber, double balance, String accountHolderName, String accountType) {

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;
    }

    public void deposit(double amount){
        if(amount > 0){
            this.balance += amount;
            System.out.println("Deposited " + amount + " to " + this.accountHolderName);
            System.out.println("Current Balance: " + this.balance);
        }
    }
    public void withdraw(double amount) throws InsufficientFundsException{
            if(amount < 0){
                System.out.println("Cannot withdraw negative amount");
                return;
        }
            else if(amount > this.balance){
                throw new InsufficientFundsException("Not enough money in the account", (amount-this.balance));
            }
            this.balance -= amount;
            System.out.println("Withdrawn " + amount + " to " + this.accountHolderName + " Success!");
            System.out.println("Current Balance: " + this.balance);
    }
    public double getBalance(){return this.balance;}
    public String getAccountHolderName(){return this.accountHolderName;}
    public int getAccountNumber(){return this.accountNumber;}

    public void displayAcc(){
        System.out.println("Account Number: " + this.accountNumber);
        System.out.println("Account Holder Name: " + this.accountHolderName);
        System.out.println("Account Type: " + this.accountType);
        System.out.println("Current Balance: " + this.balance);
    }

    @Override
    public boolean transfer(BankAccount targetAccount, double amount){
        if(targetAccount.getBalance() >= amount && amount > 0){
            this.balance -= amount;
            targetAccount.deposit(amount);
            System.out.println(this.accountHolderName + " Just transferred $" + amount + " to " + targetAccount.getAccountHolderName() + " successfully");
            System.out.println("Remaining Balance: " + this.balance);
            return true;
        }
        else System.out.println("Insufficient funds! " + this.accountHolderName + " only has " + this.balance + " and need $" + (amount - this.balance) + " to transfer " + targetAccount.accountHolderName); return false;
    }









}
