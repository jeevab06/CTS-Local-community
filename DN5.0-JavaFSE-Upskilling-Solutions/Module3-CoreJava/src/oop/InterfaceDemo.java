// Exercise 19: InterfaceDemo
// Module: Module 3 - Core Java
// Description: Demonstrates interface implementation with Guitar and Piano classes.

interface Playable {
    void play();
}

class Guitar implements Playable {
    @Override
    public void play() {
        System.out.println("Playing guitar");
    }
}

class Piano implements Playable {
    @Override
    public void play() {
        System.out.println("Playing piano");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Playable guitar = new Guitar();
        Playable piano = new Piano();
        guitar.play();
        piano.play();
    }
}