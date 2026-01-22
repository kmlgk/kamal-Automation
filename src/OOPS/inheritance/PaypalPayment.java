package OOPS.inheritance;

public class PaypalPayment extends Payment{
    public void paymentss(String name){
        System.out.println(name);
    }

    public static void main(String[] args) {
        PaypalPayment response = new PaypalPayment();
        response.paymentss("implementation for the PaypalPayment");
//        response.processPayment("implementation for the PaypalPayment");
    }
}
