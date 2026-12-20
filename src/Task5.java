import java.util.Scanner;

class BankAccount {
    String accountNumber;
    int balance;

    BankAccount(String accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(int amount) {
        balance += amount;
    }

    void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Not enough money");
        }
    }

    int getBalance() {
        return balance;
    }
}

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount acc = new BankAccount("ACC001", sc.nextInt());
        while (sc.hasNext()) {
            String op = sc.next();
            int amount = sc.nextInt();
            if (op.equals("deposit")) {
                acc.deposit(amount);
            } else if (op.equals("withdraw")) {
                acc.withdraw(amount);
            }
        }
        System.out.println(acc.getBalance());
    }
}
