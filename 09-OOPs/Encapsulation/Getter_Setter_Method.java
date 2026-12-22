package OOPs.Encapsulation;

class BankAccount {

    // Private variable
    private int balance = 5000;

    // Getter method
    public int getBalance() {
        return balance;
    }

    // Setter method
    public void setBalance(int amount) {

        if (amount > 0) {
            balance = amount;
        } else {
            System.out.println("Invalid amount");
        }
    }
}

public class Getter_Setter_Method {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        // Access using getter
        System.out.println(account.getBalance());

        // Modify using setter
        account.setBalance(10000);

        System.out.println(account.getBalance());

        // Try invalid amount
        account.setBalance(-5000);
    }
}



