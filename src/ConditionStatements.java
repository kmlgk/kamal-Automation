public class ConditionStatements {
int number  = 10;
    public void checkNumbers(){
        if(number > 0){
            System.out.println(number + " : Given number is Positive");
        } else {
            System.out.println(number + " : Given number is Negative");

        }
    }
public  void checkEven() {
    if (number % 2 == 0) {
        System.out.println(number + " : The number is Even");
    } else {
        System.out.println(number + " : The number is Odd");
    }
}
    public void  LargestOfTwo() {
        int a = 15;
        int b = 20;

            if(a >b)

        {
            System.out.println("Largest number is: " + a);
        } else if(b >a)

        {
            System.out.println("Largest number is: " + b);
        } else

        {
            System.out.println("Both numbers are equal");
        }

    }
    public void voterAge() {

        int voterAge = 20;   // set age here

        if (voterAge >= 18) {
            System.out.println(voterAge + " : is eligible");
        } else {
            System.out.println(voterAge + " : is not eligible");
        }
    }

    public void charUtills(){
        char ch = 'A';
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {

            System.out.println(ch + " is a Vowel");
        } else {
            System.out.println(ch + " is a Consonant");
        }
    }
    public void LargestOfThree (){
        int a = 10; int b = 20; int c = 30;
         if (a >= b && a >= c) {
            System.out.println("Largest number is: " + a);
        } else if (b >= a && b >= c) {
            System.out.println("Largest number is: " + b);
        } else {
            System.out.println("Largest number is: " + c);
        }
    }
    public void isLeapYear(){
      int year = 2023;

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is NOT a Leap Year");
        }
    }
    public void studentGrade(){
        int marks = 78;   // Change marks to test

        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 60) {
            System.out.println("Grade: C");
        } else if (marks >= 40) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: Fail");
        }
    }
     public void divisibleBy3And5(){
         int number = 30;   // Change number to test

         if (number % 3 == 0 && number % 5 == 0) {
             System.out.println(number + " is divisible by both 3 and 5");
         } else {
             System.out.println(number + " is NOT divisible by both 3 and 5");
         }
     }
     public void WeekdayOrWeekend(){
         int day = 6;   // Change day number (1–7)

         if (day >= 1 && day <= 5) {
             System.out.println("Weekday");
         } else if (day == 6 || day == 7) {
             System.out.println("Weekend");
         } else {
             System.out.println("Invalid day number");
         }
     }
    public static void main (String[] args){
        ConditionStatements out = new ConditionStatements();
        out.checkNumbers();
        out.checkEven();
        out.LargestOfTwo();
        out.voterAge();
        out.charUtills();
        out.LargestOfThree();
        out.isLeapYear();
        out.studentGrade();
        out.divisibleBy3And5();
        out.WeekdayOrWeekend();
    }
}
