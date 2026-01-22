package OOPS.Interface;

public class InterfaceDemo {

    public static void main(String[] args) {

        /* ===== Task 1: Payment Interface ===== */
        Payment credit = new CreditCardPayment();
        Payment paypal = new PaypalPayment();

        credit.processPayment();
        paypal.processPayment();

        System.out.println("----------------");

        /* ===== Task 2: Drawable Interface ===== */
        Drawable circle = new Circle();
        Drawable rectangle = new Rectangle();

        circle.draw();
        rectangle.draw();

        System.out.println("----------------");

        /* ===== Task 3: Printable Interface ===== */
        Printable doc = new Document();
        Printable img = new ImageFile();

        doc.print();
        img.print();

        System.out.println("----------------");

        /* ===== Task 4: Playable Interface ===== */
        Playable guitar = new Guitar();
        Playable piano = new Piano();

        guitar.play();
        piano.play();
    }
}

/* ===================== Task 1 ===================== */

interface Payment {
    void processPayment();
}

class CreditCardPayment implements Payment {
    public void processPayment() {
        System.out.println("Processing payment via Credit Card");
    }
}

class PaypalPayment implements Payment {
    public void processPayment() {
        System.out.println("Processing payment via PayPal");
    }
}

/* ===================== Task 2 ===================== */

interface Drawable {
    void draw();
}

class Circle implements Drawable {
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle implements Drawable {
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

/* ===================== Task 3 ===================== */

interface Printable {
    void print();
}

class Document implements Printable {
    public void print() {
        System.out.println("Printing a Document");
    }
}

class ImageFile implements Printable {
    public void print() {
        System.out.println("Printing an Image File");
    }
}

/* ===================== Task 4 ===================== */

interface Playable {
    void play();
}

class Guitar implements Playable {
    public void play() {
        System.out.println("Playing the Guitar");
    }
}

class Piano implements Playable {
    public void play() {
        System.out.println("Playing the Piano");
    }
}
