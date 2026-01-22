package OOPS.Abstraction;

public class Abstraction {

    public static void main(String[] args) {

        /* ===== 1) Game Character ===== */
        GameCharacter warrior = new Warrior();
        GameCharacter mage = new Mage();

        warrior.attack();
        warrior.defend();

        mage.attack();
        mage.defend();

        System.out.println("----------------");

        /* ===== 2) Device ===== */
        Device phone = new Smartphone();
        Device laptop = new Laptop();

        phone.turnOn();
        laptop.turnOn();

        System.out.println("----------------");

        /* ===== 3) Shape ===== */
        Shape circle = new Circle(5);
        Shape square = new Square(4);

        circle.calculateArea();
        square.calculateArea();

        System.out.println("----------------");

        /* ===== 4) Payment ===== */
        Payment bank = new BankTransfer();
        Payment mobile = new MobilePayment();

        bank.makePayment();
        mobile.makePayment();
    }
}

/* ===================== 1) GAME CHARACTER ===================== */

abstract class GameCharacter {
    abstract void attack();
    abstract void defend();
}

class Warrior extends GameCharacter {
    public void attack() {
        System.out.println("Warrior attacks with sword");
    }

    public void defend() {
        System.out.println("Warrior defends with shield");
    }
}

class Mage extends GameCharacter {
    public void attack() {
        System.out.println("Mage attacks with magic spell");
    }

    public void defend() {
        System.out.println("Mage defends using magic barrier");
    }
}

/* ===================== 2) DEVICE ===================== */

abstract class Device {
    abstract void turnOn();
}

class Smartphone extends Device {
    public void turnOn() {
        System.out.println("Smartphone is turned on");
    }
}

class Laptop extends Device {
    public void turnOn() {
        System.out.println("Laptop is turned on");
    }
}

/* ===================== 3) SHAPE ===================== */

abstract class Shape {
    abstract void calculateArea();
}

class Circle extends Shape {
    double radius;

    Circle(double r) {
        radius = r;
    }

    public void calculateArea() {
        System.out.println("Circle Area: " + (3.14 * radius * radius));
    }
}

class Square extends Shape {
    double side;

    Square(double s) {
        side = s;
    }

    public void calculateArea() {
        System.out.println("Square Area: " + (side * side));
    }
}

/* ===================== 4) PAYMENT ===================== */

abstract class Payment {
    abstract void makePayment();
}

class BankTransfer extends Payment {
    public void makePayment() {
        System.out.println("Payment made via Bank Transfer");
    }
}

class MobilePayment extends Payment {
    public void makePayment() {
        System.out.println("Payment made via Mobile Payment");
    }
}
