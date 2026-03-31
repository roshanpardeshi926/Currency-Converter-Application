import java.util.Scanner;

public class CurrencyConverter { public static void main(String[] args) { Scanner scanner = new Scanner(System.in);


    double usdToEur = 0.92; // 1 USD to EUR
    double usdToGbp = 0.79; // 1 USD to GBP
    double usdToInr = 82.50; // 1 USD to INR
    double usdToJpy = 138.00; // 1 USD to JPY

    System.out.println("Welcome to the Currency Converter!");
    System.out.println("Available currencies: ");
    System.out.println("1. USD to EUR");
    System.out.println("2. USD to GBP");
    System.out.println("3. USD to INR");
    System.out.println("4. USD to JPY");
    System.out.println("5. Exit");

    while (true) {
        System.out.print("\nSelect an option (1-5): ");
        int choice = scanner.nextInt();

        if (choice == 5) {
            System.out.println("Thank you for using the Currency Converter. Goodbye!");
            break;
        }

        System.out.print("Enter amount in USD: ");
        double amountInUsd = scanner.nextDouble();
        double convertedAmount = 0.0;
        String currency = "";

        switch (choice) {
            case 1:
                convertedAmount = amountInUsd * usdToEur;
                currency = "EUR";
                break;
            case 2:
                convertedAmount = amountInUsd * usdToGbp;
                currency = "GBP";
                break;
            case 3:
                convertedAmount = amountInUsd * usdToInr;
                currency = "INR";
                break;
            case 4:
                convertedAmount = amountInUsd * usdToJpy;
                currency = "JPY";
                break;
            default:
                System.out.println("Invalid option. Please try again.");
                continue;
        }

        System.out.printf("Converted amount: %.2f %s\n", convertedAmount, currency);
    }

    scanner.close();
}

}