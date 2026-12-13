import java.util.Scanner;

public class Task5 {
    static class BankAccount {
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
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount("123456", sc.nextInt());

        while (sc.hasNext()) {
            String operation = sc.next();
            int amount = sc.nextInt();
            if (operation.equals("deposit")) {
                account.deposit(amount);
            } else if (operation.equals("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.balance);
    }
}
