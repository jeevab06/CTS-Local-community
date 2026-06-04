// Exercise 32: ExecutorServiceDemo
// Module: Module 3 - Core Java
// Description: Uses a fixed thread pool with Callable tasks and Future.get().

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorServiceDemo {
    public static void main(String[] args) throws Exception {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        try {
            Callable<String> taskOne = () -> "Task 1 completed";
            Callable<String> taskTwo = () -> "Task 2 completed";
            Callable<String> taskThree = () -> "Task 3 completed";
            List<Future<String>> futures = executorService.invokeAll(List.of(taskOne, taskTwo, taskThree));
            for (Future<String> future : futures) {
                System.out.println(future.get());
            }
        } finally {
            executorService.shutdown();
        }
    }
}