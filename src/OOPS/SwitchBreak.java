package OOPS;

import java.util.Scanner;

public class SwitchBreak {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        /* ================= SIMPLE LEVEL ================= */

        // 1. Simple Calculator
        System.out.println("Simple Calculator");
        int a = 10, b = 5;
        char op = '+';

        switch (op) {
            case '+': System.out.println("Add: " + (a + b)); break;
            case '-': System.out.println("Sub: " + (a - b)); break;
            case '*': System.out.println("Mul: " + (a * b)); break;
            case '/': System.out.println("Div: " + (a / b)); break;
            default: System.out.println("Invalid Operator");
        }

        // 2. Day of the Week
        int day = 3;
        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday"); break;
            case 5: System.out.println("Friday"); break;
            case 6: System.out.println("Saturday"); break;
            case 7: System.out.println("Sunday"); break;
            default: System.out.println("Invalid Day");
        }

        // 3. Grade Calculator
        int score = 85;
        switch (score / 10) {
            case 10:
            case 9: System.out.println("Grade A"); break;
            case 8: System.out.println("Grade B"); break;
            case 7: System.out.println("Grade C"); break;
            case 6: System.out.println("Grade D"); break;
            default: System.out.println("Fail");
        }

        // 4. Traffic Light System
        String light = "red";
        switch (light) {
            case "red": System.out.println("STOP"); break;
            case "yellow": System.out.println("READY"); break;
            case "green": System.out.println("GO"); break;
            default: System.out.println("Invalid Signal");
        }

        // 5. Month Name
        int month = 5;
        switch (month) {
            case 1: System.out.println("January"); break;
            case 2: System.out.println("February"); break;
            case 3: System.out.println("March"); break;
            case 4: System.out.println("April"); break;
            case 5: System.out.println("May"); break;
            case 6: System.out.println("June"); break;
            case 7: System.out.println("July"); break;
            case 8: System.out.println("August"); break;
            case 9: System.out.println("September"); break;
            case 10: System.out.println("October"); break;
            case 11: System.out.println("November"); break;
            case 12: System.out.println("December"); break;
            default: System.out.println("Invalid Month");
        }

        /* ================= MEDIUM LEVEL ================= */

        // 1. Menu Driven Calculator
        System.out.println("\nMenu Calculator");
        int choice = 1;
        int x = 20, y = 10;

        switch (choice) {
            case 1: System.out.println("Add: " + (x + y)); break;
            case 2: System.out.println("Sub: " + (x - y)); break;
            case 3: System.out.println("Mul: " + (x * y)); break;
            case 4: System.out.println("Div: " + (x / y)); break;
            case 5: System.out.println("Exit"); break;
            default: System.out.println("Invalid Choice");
        }

        // 2. Month Days (Non-Leap Year)
        int m = 2;
        switch (m) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                System.out.println("31 Days"); break;
            case 4: case 6: case 9: case 11:
                System.out.println("30 Days"); break;
            case 2:
                System.out.println("28 Days"); break;
            default:
                System.out.println("Invalid Month");
        }

        // 3. GPA Calculation
        char grade = 'A';
        switch (grade) {
            case 'A': System.out.println("GPA 4.0"); break;
            case 'B': System.out.println("GPA 3.0"); break;
            case 'C': System.out.println("GPA 2.0"); break;
            case 'D': System.out.println("GPA 1.0"); break;
            case 'F': System.out.println("GPA 0.0"); break;
            default: System.out.println("Invalid Grade");
        }

        // 4. Vending Machine
        int product = 2;
        switch (product) {
            case 1: System.out.println("Chips"); break;
            case 2: System.out.println("Soda"); break;
            case 3: System.out.println("Candy"); break;
            default: System.out.println("Invalid Selection");
        }

        // 5. Day Activity Planner
        int d = 6;
        switch (d) {
            case 1: System.out.println("Work Day"); break;
            case 2: System.out.println("Gym"); break;
            case 3: System.out.println("Study"); break;
            case 4: System.out.println("Meeting"); break;
            case 5: System.out.println("Project Work"); break;
            case 6: System.out.println("Relax"); break;
            case 7: System.out.println("Family Time"); break;
            default: System.out.println("Invalid Day");
        }

        sc.close();
    }
}
