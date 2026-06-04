// Exercise 38: ReflectionDemo
// Module: Module 3 - Core Java
// Description: Uses reflection to load a class, inspect its methods, and invoke one of them.

import java.lang.reflect.Method;

public class ReflectionDemo {
    public void greet() {
        System.out.println("Hello from reflection");
    }

    public static void main(String[] args) throws Exception {
        Class<?> type = Class.forName("ReflectionDemo");
        Object instance = type.getDeclaredConstructor().newInstance();
        for (Method method : type.getDeclaredMethods()) {
            System.out.println(method.getName());
        }
        Method greetMethod = type.getDeclaredMethod("greet");
        greetMethod.invoke(instance);
    }
}