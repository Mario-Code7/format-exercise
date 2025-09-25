package com.pluralsight.formatexercise;

public class FormatExercise {
    public static void main(String[] args) {
        String name = "Alice";
        int age = 25;
        double gpa = 3.6789;
        // Step 1-4:
        String name1 = String.format("Name: Alice", name);
        String name2 = String.format("Age: %d ", age);
        String name3 = String.format("GPA: %.2f", gpa);
        String name4 = String.format("Name: %s", "Age: %d", "GPA: %.2f", name, age, gpa);



        System.out.println(name1);
        System.out.println(name2);
        System.out.println(name3);
        System.out.println(name4);
        System.out.printf("Name: %s, Age: %d, GPA: %.2f",name, age, gpa);
    }
}
