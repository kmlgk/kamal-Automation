package OOPS;

import java.util.*;

public class StringsAndArray {

    public static void main(String[] args) {

        String str = "Java Programming";
        String str2 = "Java";
        int[] arr = {5, 2, 8, 1, 9, 2};

        /* ================= BASIC STRING ================= */

        System.out.println("Character Count: " + str.length());
        System.out.println("Is Empty: " + str.isEmpty());
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());
        System.out.println("Concatenate: " + str.concat(" Language"));
        System.out.println("Length: " + str.length());
        System.out.println("Contains 'Java': " + str.contains("Java"));
        System.out.println("Replace a->@: " + str.replace('a', '@'));
        System.out.println("Equals: " + str.equals(str2));

        /* ================= BASIC ARRAY ================= */

        reverseArray(arr);
        System.out.println("Array Sum: " + arraySum(arr));
        System.out.println("Min: " + minArray(arr));
        System.out.println("Max: " + maxArray(arr));
        System.out.println("Contains 8: " + containsValue(arr, 8));
        Arrays.sort(arr);
        System.out.println("Sorted: " + Arrays.toString(arr));

        /* ================= MEDIUM STRING ================= */

        countVowelsConsonants(str);
        palindromeCheck("madam");
        System.out.println("Remove Spaces: " + str.replaceAll("\\s", ""));
        System.out.println("Word Count: " + str.split("\\s+").length);
        firstNonRepeated("swiss");
        anagramCheck("listen", "silent");
        reverseEachWord("Java is easy");
        printSubStrings("abc");
        removeDuplicateChars("programming");

        /* ================= MEDIUM ARRAY ================= */

        int[] arr2 = {3, 5, 1, 9};
        mergeArrays(arr, arr2);
        secondLargest(arr);
        removeDuplicateArray(arr);
        intersection(arr, arr2);
        rotateArray(arr2, 2);
        pairWithSum(new int[]{1,2,3,4,5}, 6);
    }

    /* ================= BASIC ARRAY METHODS ================= */

    static void reverseArray(int[] arr) {
        for (int i = arr.length - 1; i >= 0; i--)
            System.out.print(arr[i] + " ");
        System.out.println();
    }

    static int arraySum(int[] arr) {
        int sum = 0;
        for (int i : arr) sum += i;
        return sum;
    }

    static int minArray(int[] arr) {
        int min = arr[0];
        for (int i : arr) if (i < min) min = i;
        return min;
    }

    static int maxArray(int[] arr) {
        int max = arr[0];
        for (int i : arr) if (i > max) max = i;
        return max;
    }

    static boolean containsValue(int[] arr, int val) {
        for (int i : arr) if (i == val) return true;
        return false;
    }

    /* ================= MEDIUM STRING METHODS ================= */

    static void countVowelsConsonants(String s) {
        int v = 0, c = 0;
        for (char ch : s.toLowerCase().toCharArray()) {
            if (Character.isLetter(ch)) {
                if ("aeiou".indexOf(ch) != -1) v++;
                else c++;
            }
        }
        System.out.println("Vowels: " + v + ", Consonants: " + c);
    }

    static void palindromeCheck(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        System.out.println("Palindrome: " + s.equals(rev));
    }

    static void firstNonRepeated(String s) {
        for (char ch : s.toCharArray())
            if (s.indexOf(ch) == s.lastIndexOf(ch)) {
                System.out.println("First Non-Repeated: " + ch);
                return;
            }
    }

    static void anagramCheck(String s1, String s2) {
        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        System.out.println("Anagram: " + Arrays.equals(a, b));
    }

    static void reverseEachWord(String s) {
        for (String word : s.split(" "))
            System.out.print(new StringBuilder(word).reverse() + " ");
        System.out.println();
    }

    static void printSubStrings(String s) {
        for (int i = 0; i < s.length(); i++)
            for (int j = i + 1; j <= s.length(); j++)
                System.out.println(s.substring(i, j));
    }

    static void removeDuplicateChars(String s) {
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray())
            if (sb.indexOf(String.valueOf(ch)) == -1)
                sb.append(ch);
        System.out.println("No Duplicates: " + sb);
    }

    /* ================= MEDIUM ARRAY METHODS ================= */

    static void mergeArrays(int[] a, int[] b) {
        int[] c = new int[a.length + b.length];
        System.arraycopy(a, 0, c, 0, a.length);
        System.arraycopy(b, 0, c, a.length, b.length);
        System.out.println("Merged: " + Arrays.toString(c));
    }

    static void secondLargest(int[] arr) {
        Arrays.sort(arr);
        System.out.println("Second Largest: " + arr[arr.length - 2]);
    }

    static void removeDuplicateArray(int[] arr) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int i : arr) set.add(i);
        System.out.println("Unique Array: " + set);
    }

    static void intersection(int[] a, int[] b) {
        Set<Integer> set = new HashSet<>();
        for (int i : a) set.add(i);
        System.out.print("Intersection: ");
        for (int j : b)
            if (set.contains(j)) System.out.print(j + " ");
        System.out.println();
    }

    static void rotateArray(int[] arr, int k) {
        k %= arr.length;
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++)
            res[(i + k) % arr.length] = arr[i];
        System.out.println("Rotated: " + Arrays.toString(res));
    }

    static void pairWithSum(int[] arr, int sum) {
        System.out.println("Pairs with sum " + sum + ":");
        for (int i = 0; i < arr.length; i++)
            for (int j = i + 1; j < arr.length; j++)
                if (arr[i] + arr[j] == sum)
                    System.out.println(arr[i] + "," + arr[j]);
    }
}
