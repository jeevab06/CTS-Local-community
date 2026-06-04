// Exercise 30: ThreadCreation
// Module: Module 3 - Core Java
// Description: Demonstrates thread creation by extending Thread and implementing Runnable.

class GreetingThread extends Thread {
    @Override
    public void run() {
        System.out.println("Running from extended Thread");
    }
}

class GreetingTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Running from Runnable task");
    }
}

public class ThreadCreation {
    public static void main(String[] args) throws InterruptedException {
        Thread threadOne = new GreetingThread();
        Thread threadTwo = new Thread(new GreetingTask());
        threadOne.start();
        threadTwo.start();
        threadOne.join();
        threadTwo.join();
    }
}