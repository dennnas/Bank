public class SavingsAccount extends BankAccount {

    private double interestRate;

    ///CONSTRUCTOR
    public SavingsAccount(int accountNumber, String accountHolderName, double balance, double interestRate) {
        super(accountNumber, balance, accountHolderName, "Savingss");
        this.interestRate = interestRate;
    }

    @Override
    public void displayAcc() {
        super.displayAcc(); // Calls BankAccount's displayAcc() to print name, balance, etc.
        System.out.println("Interest Rate: " + (this.interestRate * 100) + "%");
    }

    public void addInterest() {
        double intMoney = getBalance() * this.interestRate;
        deposit(intMoney);
    }

}
