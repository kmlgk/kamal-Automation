package OOPS.Collections;

import java.util.*;

public class Lists {

    public static void main(String[] args) {

        /* ========== (A) LIST ========== */

        // 1. ArrayList
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");
        fruits.add("Grapes");
        System.out.println("ArrayList (Fruits): " + fruits);

        // 2. LinkedList
        LinkedList<Integer> numbers = new LinkedList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        System.out.println("LinkedList (Numbers): " + numbers);


        /* ========== (B) SET ========== */

        // 1. HashSet
        HashSet<String> cities = new HashSet<>();
        cities.add("Chennai");
        cities.add("Bangalore");
        cities.add("Hyderabad");
        cities.add("Delhi");
        cities.add("Mumbai");
        System.out.println("HashSet (Cities): " + cities);

        // 2. LinkedHashSet
        LinkedHashSet<String> cars = new LinkedHashSet<>();
        cars.add("BMW");
        cars.add("Audi");
        cars.add("Toyota");
        cars.add("Hyundai");
        cars.add("Kia");
        System.out.println("LinkedHashSet (Car Brands): " + cars);

        // 3. TreeSet
        TreeSet<Integer> treeNumbers = new TreeSet<>();
        treeNumbers.add(5);
        treeNumbers.add(1);
        treeNumbers.add(3);
        treeNumbers.add(2);
        treeNumbers.add(4);
        System.out.println("TreeSet (Sorted Numbers): " + treeNumbers);


        /* ========== (C) MAP ========== */

        // 1. HashMap
        HashMap<Integer, String> hashMap = new HashMap<>();
        hashMap.put(1, "Java");
        hashMap.put(2, "Python");
        hashMap.put(3, "C++");
        hashMap.put(4, "JavaScript");
        hashMap.put(5, "Go");
        System.out.println("HashMap: " + hashMap);

        // 2. LinkedHashMap
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(1, "Red");
        linkedHashMap.put(2, "Blue");
        linkedHashMap.put(3, "Green");
        linkedHashMap.put(4, "Yellow");
        linkedHashMap.put(5, "Black");
        System.out.println("LinkedHashMap: " + linkedHashMap);

        // 3. TreeMap
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(3, "Three");
        treeMap.put(1, "One");
        treeMap.put(5, "Five");
        treeMap.put(2, "Two");
        treeMap.put(4, "Four");
        System.out.println("TreeMap (Sorted): " + treeMap);
    }
}


