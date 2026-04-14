import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Example fixed rate (You can replace with API later)
        double exchangeRate = 83.0; // USD to INR

        System.out.println("Enter amount in USD:");
        double amount = scanner.nextDouble();

        double convertedAmount = amount * exchangeRate;

        System.out.println("Converted Amount: ₹ " + convertedAmount);

        scanner.close();
    }
}
