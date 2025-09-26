package com.pluralsight.formatexercise;

public class FormatExercise {
    public static void main(String[] args) {
        String name = "Alice";
        int age = 25;
        double gpa = 3.6789;
        // Step 1-4:
        String formattedName = String.format("Name: %s", name);
        String formattedAge = String.format("Age: %d ", age);
        String formattedGpa = String.format("GPA: %.2f", gpa);
        String combined = String.format("Name: %s, Age: %d, GPA: %.2f", name, age, gpa);

        System.out.println(formattedName);
        System.out.println(formattedAge);
        System.out.println(formattedGpa);
        System.out.println(combined);
        System.out.printf("Name: %s, Age: %d, GPA: %.2f",name, age, gpa);
    }
}
