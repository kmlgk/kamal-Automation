package OOPS.Casting;

public class Vehicles {

    // -------- Task 1: Vehicle Upcasting --------
    public void move() {
        System.out.println("Vehicle is moving");
    }

    public static void main(String[] args) {

        // Vehicle Upcasting
        Vehicles car = new Car();
        Vehicles bike = new Bike();

        car.move();
        bike.move();

        System.out.println("---------------");

        // -------- Task 2: Employee Upcasting --------
        Employee emp1 = new Manager();
        Employee emp2 = new Developer();

        emp1.work();
        emp2.work();
    }
}

/* ===== Task 1 Classes ===== */
class Car extends Vehicles {
    @Override
    public void move() {
        System.out.println("Car is moving");
    }
}

class Bike extends Vehicles {
    @Override
    public void move() {
        System.out.println("Bike is moving");
    }
}

/* ===== Task 2 Classes ===== */
class Employee {
    public void work() {
        System.out.println("Employee is working");
    }
}

class Manager extends Employee {
    @Override
    public void work() {
        System.out.println("Manager is managing the team");
    }
}

class Developer extends Employee {
    @Override
    public void work() {
        System.out.println("Developer is writing code");
    }
}
