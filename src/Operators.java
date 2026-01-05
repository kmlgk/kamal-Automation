public class Operators {

    // 1. Arithmetic operations
    public void arithmeticOperations(int a, int b) {
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));

        if (b != 0) {
            System.out.println("Division: " + (a / b));
            System.out.println("Modulus: " + (a % b));
        } else {
            System.out.println("Division and Modulus not possible");
        }
    }

    // 2. Area and perimeter of rectangle
    public void rectangleAreaPerimeter(int length, int width) {
        int area = length * width;
        int perimeter = 2 * (length + width);
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
    }

    // 3. Swap two numbers without third variable
    public void swapNumbers(int a, int b) {
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After swap: a = " + a + ", b = " + b);
    }

    // 4. Simple Interest
    public void simpleInterest(int principal, int rate, int time) {
        int si = (principal * rate * time) / 100;
        System.out.println("Simple Interest: " + si);
    }

    // 5. Even or Odd
    public void evenOrOdd(int number) {
        if (number % 2 == 0) {
            System.out.println(number + " is Even");
        } else {
            System.out.println(number + " is Odd");
        }
    }

    // 6. Compare two numbers
    public void compareNumbers(int a, int b) {
        if (a > b) {
            System.out.println(a + " is greater than " + b);
        } else if (a < b) {
            System.out.println(a + " is smaller than " + b);
        } else {
            System.out.println("Both numbers are equal");
        }
    }

    // 7. Student pass condition (AND)
    public void studentPass(int marks, int attendance) {
        if (marks >= 35 && attendance >= 75) {
            System.out.println("Student Passed");
        } else {
            System.out.println("Student Failed");
        }
    }

    // 8. Discount eligibility (OR)
    public void discountEligibility(int amount, boolean isPremium) {
        if (amount > 1000 || isPremium) {
            System.out.println("Discount Eligible");
        } else {
            System.out.println("Not Eligible for Discount");
        }
    }

    // 9. Age between 20 and 60
    public void ageCheck(int age) {
        if (age >= 20 && age <= 60) {
            System.out.println("Age is within range");
        } else {
            System.out.println("Age is out of range");
        }
    }

    // 10. Identity verification (AND / OR)
    public void identityVerification(boolean aadhaar, boolean pan, boolean drivingLicense) {
        if ((aadhaar && pan) || drivingLicense) {
            System.out.println("Identity Verified");
        } else {
            System.out.println("Identity Not Verified");
        }
    }

    // Main Method
    public static void main(String[] args) {

        Operators op = new Operators();

        op.arithmeticOperations(10, 5);
        op.rectangleAreaPerimeter(10, 5);
        op.swapNumbers(3, 7);
        op.simpleInterest(1000, 5, 2);
        op.evenOrOdd(9);
        op.compareNumbers(10, 20);
        op.studentPass(40, 80);
        op.discountEligibility(900, true);
        op.ageCheck(35);
        op.identityVerification(true, true, false);
    }
}