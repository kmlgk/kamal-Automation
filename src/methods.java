import java.util.Arrays;  // Needed for Arrays.sort() and Arrays.equals()

public class methods {

    // 1. Count Total Zeros in Array
    public static int countZeros(int[] arr) {
        int count = 0;
        for (int num : arr) {
            if (num == 0) count++;
        }
        return count;
    }

    // 2. Print All Prime Numbers in Array
    public static void printPrimes(int[] arr) {
        System.out.print("Prime numbers: ");
        for (int num : arr) {
            if (isPrime(num)) System.out.print(num + " ");
        }
        System.out.println();
    }

    private static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // 3. Remove Vowels from a String
    public static String removeVowels(String str) {
        return str.replaceAll("(?i)[aeiou]", "");
    }

    // 4. Check Armstrong Number
    public static boolean isArmstrong(int num) {
        int original = num, sum = 0;
        while (num != 0) {
            int digit = num % 10;
            sum += digit * digit * digit;
            num /= 10;
        }
        return sum == original;
    }

    // 5. Second Largest Number
    public static int secondLargest(int[] arr) {
        Arrays.sort(arr);
        return arr[arr.length - 2];
    }

    // 6. Check Anagram
    public static boolean isAnagram(String str1, String str2) {
        char[] a = str1.toCharArray();
        char[] b = str2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    // 7. Longest Word in a Sentence
    public static String longestWord(String sentence) {
        String[] words = sentence.split(" ");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) longest = word;
        }
        return longest;
    }

    // 8. Capitalize First Letter of Each Word
    public static String capitalizeWords(String sentence) {
        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }
        return result.toString().trim();
    }

    // 9. Count Positive, Negative, and Zeros
    public static void countPosNegZero(int[] arr) {
        int pos = 0, neg = 0, zero = 0;
        for (int num : arr) {
            if (num > 0) pos++;
            else if (num < 0) neg++;
            else zero++;
        }
        System.out.println("Positives: " + pos + ", Negatives: " + neg + ", Zeros: " + zero);
    }

    // 10. Replace a Specific Character in a String
    public static String replaceChar(String str, char oldChar, char newChar) {
        return str.replace(oldChar, newChar);
    }

    // Main method to test all tasks
    public static void main(String[] args) {

        // 1
        int[] arr1 = {0, 1, 0, 2, 3, 0};
        System.out.println("Total zeros: " + countZeros(arr1));

        // 2
        int[] arr2 = {4, 5, 6, 7, 8, 11};
        printPrimes(arr2);

        // 3
        String str = "Hello World";
        System.out.println("Without vowels: " + removeVowels(str));

        // 4
        int num = 153;
        System.out.println("Is Armstrong: " + isArmstrong(num));

        // 5
        int[] arr3 = {10, 20, 40, 30, 50};
        System.out.println("Second largest: " + secondLargest(arr3));

        // 6
        String s1 = "listen", s2 = "silent";
        System.out.println("Are anagrams: " + isAnagram(s1, s2));

        // 7
        String sentence = "Java is super powerful";
        System.out.println("Longest word: " + longestWord(sentence));

        // 8
        String sentence2 = "java is fun";
        System.out.println("Capitalized: " + capitalizeWords(sentence2));

        // 9
        int[] arr4 = {0, 1, -2, 3, -5, 0};
        countPosNegZero(arr4);

        // 10
        String word = "banana";
        System.out.println("Replaced: " + replaceChar(word, 'a', 'o'));
    }
}
