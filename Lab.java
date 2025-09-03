import java.util.Scanner;

public class Lab {
    public static Scanner scanner = new Scanner(System.in);

    public static String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public static double getIntInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextDouble();
    }

    public static void main(String[] args) {

        // Problem 2
        double money = getIntInput("Enter an amount in dollars and cents (e.g. 11.56): ");
        int cents = (int)(money * 100);

        final int CENTS_IN_DOLLAR = 100;
        final int CENTS_IN_QUARTER = 25;
        final int CENTS_IN_DIME = 10;
        final int CENTS_IN_NICKEL = 5;
        final int CENTS_IN_PENNY = 1;

        int Dollars = 0;
        int Quarters = 0;
        int Dimes = 0;
        int Nickels = 0;
        int pennies = 0;

        Dollars = (cents/CENTS_IN_DOLLAR);
        cents %= 100;
        System.out.println("Dollars: " + Dollars);

        Quarters = cents / CENTS_IN_QUARTER;
        cents %= 25;
        System.out.println("Quarters: " + Quarters);

        int amount_of_Dimes = cents / CENTS_IN_DIME;
        cents %= 10;
        System.out.println("Dimes: " + amount_of_Dimes);

        int amount_of_Nickels = cents / CENTS_IN_NICKEL;
        cents %= 5;
        System.out.println("Nickels: " + amount_of_Nickels);

        int amount_of_Pennies = cents / CENTS_IN_PENNY;
        cents %= 1;
        System.out.println("Pennies: " + amount_of_Pennies);

    }
}