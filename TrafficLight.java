import java.util.Scanner;

/*
Unit 3 Project 2: TrafficLight
Create a TrafficLight class with color and duration, plus methods to change color and check red/green.
Author: Michael Efrece
Course: COP2800
*/

public class TrafficLight {

    // Attributes
    String color;
    int duration; // in seconds

    // Constructor
    public TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

    // Method: change the light's color
    public void changeColor(String newColor) {
        this.color = newColor;
    }

    // Method: check if the light is red
    public boolean isRed() {
        boolean result = this.color.equalsIgnoreCase("RED");
        return result;
    }

    // Method: check if the light is green
    public boolean isGreen() {
        boolean result = this.color.equalsIgnoreCase("GREEN");
        return result;
    }

    // Method: return a readable description of the light's current state
    public String toString() {
        String output = "TrafficLight [Color: " + this.color + ", Duration: " + this.duration + " seconds]";
        return output;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Create initial TrafficLight and print state
        TrafficLight light = new TrafficLight("RED", 30);
        System.out.println("Initial state: " + light.toString());
        System.out.println("Is red? " + light.isRed());
        System.out.println("Is green? " + light.isGreen());

        // First color change
        System.out.print("\nEnter new color: ");
        String firstColor = input.nextLine();
        light.changeColor(firstColor.toUpperCase());
        System.out.println("Updated state: " + light.toString());
        System.out.println("Is red? " + light.isRed());
        System.out.println("Is green? " + light.isGreen());

        // Second color change
        System.out.print("\nEnter new color: ");
        String secondColor = input.nextLine();
        light.changeColor(secondColor.toUpperCase());
        System.out.println("Updated state: " + light.toString());
        System.out.println("Is red? " + light.isRed());
        System.out.println("Is green? " + light.isGreen());

        input.close();
    }
}
