package week5;

abstract class Vehicle {
    abstract void wheel();

    void door() {
        System.out.println("Vehicle has doors");
    }
}

public class FourFive extends Vehicle {
    void wheel() {
        System.out.println("Bus has 6 wheels");
    }

    public static void main(String[] args) {
        FourFive b = new FourFive();  
        b.wheel();
        b.door();
    }
}