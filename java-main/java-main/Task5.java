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
        BankAccount account = new BankAccount("123456", Integer.parseInt(sc.nextLine().trim()));

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                break;
            }
            String[] parts = line.split(" ");
            int amount = Integer.parseInt(parts[1]);
            if (parts[0].equals("deposit")) {
                account.deposit(amount);
            } else if (parts[0].equals("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.balance);
    }
}
