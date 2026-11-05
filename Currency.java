package currencyConverter;

import java.util.Scanner;

public class Currency {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double amount, convertedAmount;
        int choice;

        System.out.println("===== CURRENCY CONVERTER =====");
        System.out.println("1. INR to USD");
        System.out.println("2. USD to INR");
        System.out.println("3. INR to EUR");
        System.out.println("4. EUR to INR");
        System.out.println("5. INR to GBP");
        System.out.println("6. GBP to INR");

        System.out.print("\nEnter your choice: ");
        choice = sc.nextInt();

        System.out.print("Enter amount: ");
        amount = sc.nextDouble();

        switch (choice) {

            case 1:
                convertedAmount = amount / 88.5;
                System.out.println("USD: " + convertedAmount);
                break;

            case 2:
                convertedAmount = amount * 88.5;
                System.out.println("INR: " + convertedAmount);
                break;

            case 3:
                convertedAmount = amount / 102.5;
                System.out.println("EUR: " + convertedAmount);
                break;

            case 4:
                convertedAmount = amount * 102.5;
                System.out.println("INR: " + convertedAmount);
                break;

            case 5:
                convertedAmount = amount / 117.5;
                System.out.println("GBP: " + convertedAmount);
                break;

            case 6:
                convertedAmount = amount * 117.5;
                System.out.println("INR: " + convertedAmount);
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
