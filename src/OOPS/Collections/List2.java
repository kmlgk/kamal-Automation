package OOPS.Collections;

import java.util.*;

public class List2 {

    public static void main(String[] args) {

        /* ========= ArrayList : Library ========= */
        Library library = new Library();
        library.addBook(new Book("Java", "James", "101"));
        library.addBook(new Book("Python", "Guido", "102"));
        library.displayBooks();
        library.searchByTitle("Java");
        library.removeByIsbn("101");
        library.displayBooks();

        /* ========= LinkedList : Task ========= */
        TaskManager taskManager = new TaskManager();
        taskManager.addTask(new Task("Learn Java", "2026-01-30", false));
        taskManager.addTask(new Task("Practice Collections", "2026-02-01", false));
        taskManager.markCompleted(0);
        taskManager.displayTasks();

        /* ========= HashSet : Student ========= */
        EnrollmentSystem enroll = new EnrollmentSystem();
        enroll.addStudent(new Student("Kamal", 1));
        enroll.addStudent(new Student("Raj", 2));
        enroll.displayStudents();

        /* ========= LinkedHashSet : Playlist ========= */
        Playlist playlist = new Playlist();
        playlist.addSong(new Song("Believer", "Imagine Dragons"));
        playlist.addSong(new Song("Shape of You", "Ed Sheeran"));
        playlist.displaySongs();

        /* ========= TreeSet : Event ========= */
        EventManager eventManager = new EventManager();
        eventManager.addEvent(new Event("Workshop", "2026-01-25"));
        eventManager.addEvent(new Event("Conference", "2026-02-10"));
        eventManager.displayEvents();

        /* ========= HashMap : Inventory ========= */
        Inventory inventory = new Inventory();
        inventory.addItem(new Item("Mouse", 500), 10);
        inventory.addItem(new Item("Keyboard", 1500), 5);
        inventory.displayInventory();

        /* ========= LinkedHashMap : Order ========= */
        OrderManager orderManager = new OrderManager();
        orderManager.addOrder(new Order("O1", "Kamal", 2000));
        orderManager.addOrder(new Order("O2", "Raj", 3500));
        orderManager.displayOrders();

        /* ========= TreeMap : Contact ========= */
        ContactManager contactManager = new ContactManager();
        contactManager.addContact(new Contact("Kamal", "99999", "k@gmail.com"));
        contactManager.addContact(new Contact("Arun", "88888", "a@gmail.com"));
        contactManager.displayContacts();
    }
}

/* ================= LIST ================= */

class Book {
    String title, author, isbn;
    Book(String t, String a, String i) { title = t; author = a; isbn = i; }
    public String toString() { return title + " | " + author + " | " + isbn; }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();
    void addBook(Book b) { books.add(b); }
    void removeByIsbn(String isbn) { books.removeIf(b -> b.isbn.equals(isbn)); }
    void searchByTitle(String title) {
        for (Book b : books)
            if (b.title.equalsIgnoreCase(title))
                System.out.println("Found: " + b);
    }
    void displayBooks() { books.forEach(System.out::println); }
}

class Task {
    String desc, date; boolean completed;
    Task(String d, String da, boolean c) { desc = d; date = da; completed = c; }
    public String toString() { return desc + " | " + date + " | " + completed; }
}

class TaskManager {
    LinkedList<Task> tasks = new LinkedList<>();
    void addTask(Task t) { tasks.add(t); }
    void markCompleted(int i) { tasks.get(i).completed = true; }
    void displayTasks() { tasks.forEach(System.out::println); }
}

/* ================= SET ================= */

class Student {
    String name; int id;
    Student(String n, int i) { name = n; id = i; }
    public boolean equals(Object o) { return o instanceof Student && id == ((Student)o).id; }
    public int hashCode() { return id; }
    public String toString() { return name + " | " + id; }
}

class EnrollmentSystem {
    HashSet<Student> students = new HashSet<>();
    void addStudent(Student s) { students.add(s); }
    void displayStudents() { students.forEach(System.out::println); }
}

class Song {
    String title, artist;
    Song(String t, String a) { title = t; artist = a; }
    public boolean equals(Object o) {
        Song s = (Song)o;
        return title.equals(s.title) && artist.equals(s.artist);
    }
    public int hashCode() { return Objects.hash(title, artist); }
    public String toString() { return title + " - " + artist; }
}

class Playlist {
    LinkedHashSet<Song> songs = new LinkedHashSet<>();
    void addSong(Song s) { songs.add(s); }
    void displaySongs() { songs.forEach(System.out::println); }
}

class Event implements Comparable<Event> {
    String name, date;
    Event(String n, String d) { name = n; date = d; }
    public int compareTo(Event e) { return date.compareTo(e.date); }
    public String toString() { return name + " | " + date; }
}

class EventManager {
    TreeSet<Event> events = new TreeSet<>();
    void addEvent(Event e) { events.add(e); }
    void displayEvents() { events.forEach(System.out::println); }
}

/* ================= MAP ================= */

class Item {
    String name; double price;
    Item(String n, double p) { name = n; price = p; }
    public boolean equals(Object o) { return name.equals(((Item)o).name); }
    public int hashCode() { return name.hashCode(); }
    public String toString() { return name + " | ₹" + price; }
}

class Inventory {
    HashMap<Item, Integer> items = new HashMap<>();
    void addItem(Item i, int q) { items.put(i, q); }
    void displayInventory() {
        items.forEach((k,v) -> System.out.println(k + " Qty:" + v));
    }
}

class Order {
    String id, customer; double amount;
    Order(String i, String c, double a) { id = i; customer = c; amount = a; }
    public String toString() { return id + " | " + customer + " | ₹" + amount; }
}

class OrderManager {
    LinkedHashMap<String, Order> orders = new LinkedHashMap<>();
    void addOrder(Order o) { orders.put(o.id, o); }
    void displayOrders() { orders.values().forEach(System.out::println); }
}

class Contact {
    String name, phone, email;
    Contact(String n, String p, String e) { name = n; phone = p; email = e; }
    public String toString() { return name + " | " + phone + " | " + email; }
}

class ContactManager {
    TreeMap<String, Contact> contacts = new TreeMap<>();
    void addContact(Contact c) { contacts.put(c.name, c); }
    void displayContacts() { contacts.values().forEach(System.out::println); }
}
