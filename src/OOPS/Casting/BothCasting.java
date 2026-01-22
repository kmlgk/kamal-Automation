package OOPS.Casting;

public class BothCasting {

    public static void main(String[] args) {

        // -------- Task 1: Book Casting --------
        Book book = new Fiction();   // Upcasting
        book.read();

        Fiction fiction = (Fiction) book; // Downcasting
        fiction.storyType();               // Fiction-specific method

        System.out.println("----------------");

        // -------- Task 2: Computer Casting --------
        Computer computer = new Desktop(); // Upcasting
        computer.compute();

        Desktop desktop = (Desktop) computer; // Downcasting
        desktop.gamingMode();                  // Desktop-specific method
    }
}

/* ===== Task 1 Classes ===== */
class Book {
    public void read() {
        System.out.println("Reading a book");
    }
}

class Fiction extends Book {
    @Override
    public void read() {
        System.out.println("Reading a fiction book");
    }

    public void storyType() {
        System.out.println("This is an imaginary story");
    }
}

class NonFiction extends Book {
    @Override
    public void read() {
        System.out.println("Reading a non-fiction book");
    }
}

/* ===== Task 2 Classes ===== */
class Computer {
    public void compute() {
        System.out.println("Computer is computing");
    }
}

class Desktop extends Computer {
    @Override
    public void compute() {
        System.out.println("Desktop computer is computing");
    }

    public void gamingMode() {
        System.out.println("Gaming mode enabled");
    }
}

class Laptop extends Computer {
    @Override
    public void compute() {
        System.out.println("Laptop computer is computing");
    }
}
