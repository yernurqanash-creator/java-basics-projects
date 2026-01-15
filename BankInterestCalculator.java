import java.util.Scanner;

public class BankInterestCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter interest rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter years: ");
        int years = sc.nextInt();

        double total = amount;

        for (int i = 1; i <= years; i++) {
            total += total * rate / 100;
        }

        System.out.println("Total amount after " + years + " years: " + total);

        sc.close();
    }
}