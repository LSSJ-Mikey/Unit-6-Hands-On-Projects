import java.util.Scanner;

/*
Unit 3 Project 1: MinutesConversion
Goal: Convert minutes (int) into hours and days (double) using methods and formatted output.
Author: Michael Efrece
Course: COP2800
*/

public class MinutesConversion {

    // Method 1: Convert minutes to hours
    public static double convertToHours(int minutes) {
        double hours = minutes / 60.0;
        return hours;
    }

    // Method 2: Convert minutes to days
    public static double convertToDays(int minutes) {
        double days = minutes / 1440.0; // 1440 minutes in a day
        return days;
    }

    // Method 3: Build and return the formatted output string
    public static String buildOutput(int minutes, double hours, double days) {
        String result = minutes + " minutes = " +
                        String.format("%.3f", hours) + " hours = " +
                        String.format("%.3f", days) + " days";
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of minutes (integer >= 0): ");

        // Read minutes from user
        int minutes = input.nextInt();

        // Validate: minutes must be 0 or greater
        if (minutes < 0) {
            System.out.println("Error: Please enter a non-negative integer.");
            input.close();
            return;
        }

        // Compute hours and days using methods
        double hours = convertToHours(minutes);
        double days = convertToDays(minutes);

        // Print formatted output using buildOutput method
        System.out.println(buildOutput(minutes, hours, days));

        input.close();
    }
}
