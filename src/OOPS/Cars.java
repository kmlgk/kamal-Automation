package OOPS;

public class Cars {
    public void carMake(String make){
        System.out.println(make + " : Make");
    }
    public void carModel(String model){
        System.out.println(model + " : Model");
    }
    public void carYear(int year) {
        System.out.println(year + " : Year");
    }
    public static void main(String[] args){
        Cars data = new Cars();
        data.carMake("Hyundai");
        data.carModel("i10");
        data.carYear(2026);

    }
}

