// Exercise 33: Java Modules - com.greetings
// Module: Module 3 - Core Java
// Description: Uses StringUtils from the exported com.utils module.

package com.greetings;

import com.utils.StringUtils;

public class Main {
    public static void main(String[] args) {
        System.out.println(StringUtils.normalize("  Community Portal  "));
    }
}