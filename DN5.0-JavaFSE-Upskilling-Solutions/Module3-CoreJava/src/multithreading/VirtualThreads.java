// Exercise 31: VirtualThreads
// Module: Module 3 - Core Java
// Description: Launches a large number of virtual threads and compares the approach with traditional threads.

import java.util.ArrayList;
import java.util.List;

public class VirtualThreads {
    public static void main(String[] args) throws InterruptedException {
        List<Thread> virtualThreads = new ArrayList<>();
        for (int i = 0; i < 100_000; i++) {
            virtualThreads.add(Thread.ofVirtual().start(() -> {}));
        }
        for (Thread thread : virtualThreads) {
            thread.join();
        }
        System.out.println("Started and joined 100000 virtual threads.");

        List<Thread> platformThreads = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            Thread thread = new Thread(() -> {});
            platformThreads.add(thread);
            thread.start();
        }
        for (Thread thread : platformThreads) {
            thread.join();
        }
        System.out.println("Compared with a smaller batch of traditional threads.");
    }
}