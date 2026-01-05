public class Strings {

    String name = "Kamal";
    String text1 = "QA";
    String text2 = "Automation";
    String str = "Java Program";
     String checkText = "JAVA";

    public void stringLength() {
        int length = name.trim().length();
        System.out.println(length);
    }
    public void checkEmptyString(){
        int length = name.trim().length();
        System.out.println(length +  "length");
    }
    public void toUpperCase(){
        String upperCase = name.toUpperCase();
        System.out.println(upperCase  + ": to uppercase");
    }
    public void toLowerCase(){
        String LowerCase = name.toLowerCase();
        System.out.println(LowerCase  + ": to LowerCase");
    }
    public void concatTwoString(){
        String output = text1.concat(text2);
        System.out.println(output + ": concat data ");
    }
    public void findLength(){
        int length = name.length();
        System.out.println(length + " : length ");
    }
    public void checkSubString() {

        boolean output = checkText.contains(" ");
        String checkText = "JAVA";
        if (output) {
            System.out.println("Substring is present");
        } else {
            System.out.println("Substring is not present");
        }
    }
    public void replaceString(){
        String oldstring = "Hai Qa" ;
//        String newstring = "Hai Java" ;

        String replacedstring = oldstring.replace("Qa" , "Java");
        System.out.println(replacedstring + ": new replaced string ");
    }
    public void checkTwoStrings(){
        if(text1 == text2){
            System.out.println("Both strings are equal");
        } else {
            System.out.println("Not equal strings");
        }

    }
    public void reverseArray() {
        String word = "ABCD";

        for (int i = word.length() - 1; i >= 0; i--) {
            System.out.print(word.charAt(i));
        }
    }

    public void sumArray(){
        int[] numbers = {10, 20, 30, 40};
        int sum = 0;

        for (int num : numbers) {
            sum += num;
        }

        System.out.println("Sum of array elements: " + sum);
    }

    public void findSmallestNumber(){
        int[] numbers = {7, 4, 8, 2, 9};

        int smallest = numbers[0];

        for (int num : numbers) {
            if (num < smallest) {
                smallest = num;
            }
        }

        System.out.println("Smallest element: " + smallest);

    }
    public void findMinimumNumber(){
        int[] numbers = {8, 3, 6, 2, 9};

        int min = numbers[0]; // assume first element is minimum

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        System.out.println("Minimum element in the array: " + min);

    }
    public void findMaximumNumber(){
        int[] numbers = {7, 4, 8, 2, 9};

        int maximum = numbers[0];  // assume first element is maximum

        for (int num : numbers) {
            if (num > maximum) {
                maximum = num;
            }
        }

        System.out.println("Maximum element: " + maximum);

    }

    public static void main(String[] args) {
        Strings obj = new Strings();
        obj.stringLength();
        obj.checkEmptyString();
        obj.toUpperCase();
        obj.toLowerCase();
        obj.concatTwoString();
        obj.findLength();
       // obj.checkSubString();
        obj.replaceString();
        obj.checkTwoStrings();
        obj.reverseArray();
        obj.sumArray();
        obj.findSmallestNumber();
        obj.findMinimumNumber();
        obj.findMaximumNumber();
    }
}
