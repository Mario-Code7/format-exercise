package com.pluralsight.formatexercise;
import java.util.*;

public class ScannerApp {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("First Name?: ");
        String name = myScanner.nextLine();
        System.out.printf("Nice to meet you, %s",name);
        System.out.println();

        //Step 2:
        System.out.print("What is your age?: ");
        int age = myScanner.nextInt();
        System.out.printf("My age is %d", age);
        System.out.println();

        //Step 3:
        System.out.println("What is your height in meters?: ");
        double height = myScanner.nextDouble();
        System.out.printf("Height is %.2f meters.%n ", height);

        //Step 4:
        System.out.println("Do you like Java?(True/False): ");
        boolean likesJava = myScanner.nextBoolean();
        if (likesJava) {
            System.out.println("Great, that is wonderful news!");
        }
        else {
            System.out.println("That's okay, maybe you'll like it later");
        }
    }
}
