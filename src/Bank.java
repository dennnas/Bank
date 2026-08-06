import java.util.HashMap;
import java.util.Map;
public class Bank {
    private HashMap<Integer, BankAccount> accounts;
    //private ArrayList<BankAccount> accounts = new ArrayList<>();
    //is another way to declare and initialize the list directly
    public Bank() {
        this.accounts = new HashMap<>();
    }

    public boolean addAccount(BankAccount account) {
        int tempAcc = account.getAccountNumber();

        if(accounts.containsKey(tempAcc)) {
            System.out.println("Account number already exists");
            return false;
        }
        accounts.put(tempAcc, account);
        System.out.println("Account number added successfully!");
        return true;
    }

    public BankAccount findAccount(int account) {
        return accounts.get(account);
    }

    public void displayAllAccounts(){
        if(accounts.isEmpty()){
            System.out.println("There are no accounts in the bank!");
            return;
        }

        for (BankAccount acc : accounts.values()) {
            acc.displayAcc();
            System.out.println("-------------------");
        }
    }

    public boolean removeAccount(int account) {
        if(!accounts.containsKey(account)){
            System.out.println("Account number does not exist");
            return false;
        }
        accounts.remove(account);
        System.out.println("Account number removed successfully!");
        return true;

    }




}
