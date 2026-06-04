// Exercise 17: CarDemo
// Module: Module 3 - Core Java
// Description: Demonstrates a simple Car class with a displayDetails() method.

class Car {
    private final String make;
    private final String model;
    private final int year;

    Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    void displayDetails() {
        System.out.println(year + " " + make + " " + model);
    }
}

public class CarDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Corolla", 2025);
        car.displayDetails();
    }
}