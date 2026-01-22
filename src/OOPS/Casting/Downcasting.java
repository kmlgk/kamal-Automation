package OOPS.Casting;

public class Downcasting {

    public static void main(String[] args) {

        // -------- Task 1: Device Downcasting --------
        Device device = new Smartphone();   // Upcasting
        device.turnOn();

        Smartphone phone = (Smartphone) device; // Downcasting
        phone.call();  // Smartphone-specific method

        System.out.println("----------------");

        // -------- Task 2: Instrument Downcasting --------
        Instrument instrument = new Guitar(); // Upcasting
        instrument.play();

        Guitar guitar = (Guitar) instrument; // Downcasting
        guitar.tune(); // Guitar-specific method
    }
}

/* ===== Task 1 Classes ===== */
class Device {
    public void turnOn() {
        System.out.println("Device is turned on");
    }
}

class Smartphone extends Device {
    @Override
    public void turnOn() {
        System.out.println("Smartphone is turned on");
    }

    public void call() {
        System.out.println("Making a phone call");
    }
}

class Laptops extends Device {
    @Override
    public void turnOn() {
        System.out.println("Laptop is turned on");
    }
}

/* ===== Task 2 Classes ===== */
class Instrument {
    public void play() {
        System.out.println("Instrument is playing");
    }
}

class Guitar extends Instrument {
    @Override
    public void play() {
        System.out.println("Guitar is playing");
    }

    public void tune() {
        System.out.println("Guitar is being tuned");
    }
}

class Piano extends Instrument {
    @Override
    public void play() {
        System.out.println("Piano is playing");
    }
}
