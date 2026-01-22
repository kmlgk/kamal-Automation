package OOPS.inheritance;

public class CreditCardPayment  extends Payment{

    public void payments(String name){
        System.out.println(name);
    }
    public static void main(String[] args) {
        CreditCardPayment cardPayment = new CreditCardPayment();
        cardPayment.payments("implementation for the CreditCardPayment");
//        cardPayment.processPayment("implementation for the CreditCardPayment");
    }

}
