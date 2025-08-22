import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter account number: ");
            int number = sc.nextInt();
            sc.nextLine(); // limpa buffer

            System.out.print("Enter account holder: ");
            String holder = sc.nextLine();

            System.out.print("Enter initial balance: ");
            double balance = sc.nextDouble();

            System.out.print("Enter withdraw limit: ");
            double limit = sc.nextDouble();

            Account acc = new Account(number, holder, balance, limit);
            System.out.println(acc);

            // Saque
            System.out.print("Enter amount for withdraw: ");
            double amount = sc.nextDouble();

            try {
                acc.withdraw(amount);
                System.out.println("New balance: $" + String.format("%.2f", acc.getBalance()));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

