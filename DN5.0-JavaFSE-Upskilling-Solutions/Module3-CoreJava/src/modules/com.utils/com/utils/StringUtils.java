// Exercise 33: Java Modules - com.utils
// Module: Module 3 - Core Java
// Description: Provides a reusable utility method for string normalization.

package com.utils;

public class StringUtils {
    public static String normalize(String input) {
        return input == null ? "" : input.trim().toLowerCase();
    }
}