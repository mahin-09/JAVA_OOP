
    
class Wallet {

    private double balance;
    private final int id;
    private String lastWithdrawMode;

    private static int counter = 1;

    Wallet() {
        this(0);
    }

    Wallet(double balance) {
        this.balance = balance;
        this.id = counter++;
        this.lastWithdrawMode = "NONE";
    }

    double deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit amount");
        }

        return balance;
    }

    double withdraw(double amount) {
        return withdraw(amount, "NORMAL");
    }

    double withdraw(double amount, String mode) {

        if (!mode.equals("NORMAL") &&
            !mode.equals("ATM") &&
            !mode.equals("ONLINE")) {
            System.out.println("Invalid withdrawal mode");
            return balance;
        }

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            lastWithdrawMode = mode;
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }

        return balance;
    }

    int getId() {
        return id;
    }

    double getBalance() {
        return balance;
    }

    String getLastWithdrawMode() {
        return lastWithdrawMode;
    }
}

public class prac4_contd {

    static void addBonus(Wallet wallet, double amount) {
        wallet.deposit(amount);
    }

    static void swapWalletReferences(Wallet w1, Wallet w2) {
        Wallet temp = w1;
        w1 = w2;
        w2 = temp;
    }

    public static void main(String[] args) {

        Wallet wallet1 = new Wallet();
        Wallet wallet2 = new Wallet(1000);

        System.out.println("Wallet 1 ID: " + wallet1.getId());
        System.out.println("Wallet 1 Balance: " + wallet1.getBalance());

        System.out.println("Wallet 2 ID: " + wallet2.getId());
        System.out.println("Wallet 2 Balance: " + wallet2.getBalance());

        System.out.println("--------------------");

        wallet1.deposit(500);
        System.out.println("Wallet 1 after deposit: " + wallet1.getBalance());

        wallet2.withdraw(200);
        System.out.println("Wallet 2 after withdrawal: " + wallet2.getBalance());

        System.out.println("--------------------");

        wallet2.withdraw(300, "ATM");
        System.out.println("Wallet 2 after ATM withdrawal: " + wallet2.getBalance());

        System.out.println("Last withdrawal mode: " + wallet2.getLastWithdrawMode());

        wallet2.withdraw(100, "ONLINE");
        System.out.println("Last withdrawal mode: " + wallet2.getLastWithdrawMode());

        System.out.println("--------------------");

        addBonus(wallet1, 100);
        System.out.println("Wallet 1 after bonus: " + wallet1.getBalance());

        System.out.println("--------------------");

        System.out.println("Before swapping references:");
        System.out.println("Wallet 1 ID: " + wallet1.getId());
        System.out.println("Wallet 2 ID: " + wallet2.getId());

        swapWalletReferences(wallet1, wallet2);

        System.out.println("After calling swap method:");
        System.out.println("Wallet 1 ID: " + wallet1.getId());
        System.out.println("Wallet 2 ID: " + wallet2.getId());
    }
}


