package com.yurii.pavlenko.app;

import java.util.ArrayList;
import java.util.List;

/**
 * Application demonstrating how a Runnable lambda captures a list reference and modifies its contents.
 */
public class ThinkingBoardApp {

    public static void main(String[] args) {
        // Dynamic list acting as our shared team board
        List<String> words = new ArrayList<>();

        System.out.println("=== Shared Thinking Board Status ===");
        System.out.println("Initial Board State: " + words);

        // Defining a lambda that captures the 'words' reference and modifies the underlying list
        Runnable addGreetingTask = () -> words.add("Hello");

        System.out.println("Executing Digital Assistant Task...");

        // Executing the action to modify the shared collection state
        addGreetingTask.run();

        System.out.println("Final Board State: " + words);
    }
}