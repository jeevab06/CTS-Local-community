// Exercise 18: InheritanceDemo
// Module: Module 3 - Core Java
// Description: Shows inheritance and method overriding with an Animal and Dog.

class Animal {
    void makeSound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.makeSound();
    }
}