# Shared Thinking Board: Modifying Captured State (JavaBasics_Task_502_V0.1)

## 📖 Description
When a lambda expression captures a reference to an object, it cannot change the reference itself, but it can safely modify the internal state of that object. This project explores this side-effect capability using the **`Runnable` interface**. We simulate a shared digital "thinking board" represented by a mutable `ArrayList`. A localized task encapsulates this board, and when executed via the `.run()` method, it injects data directly into the shared repository, demonstrating how detached behavioral blocks interact with shared application memory.

## 📋 Requirements Compliance
- **Shared Reference Capture**: Instantiated a mutable `ArrayList` and captured its reference within a lambda block.
- **State Mutation**: Programmed the `Runnable` lambda to modify the internal state of the captured list using the `.add()` operation.
- **Deferred Mutation Execution**: Triggered the behavioral modification dynamically via the formal `.run()` contract.

## 🚀 Architectural Stack
- Java 17+ (Collections Framework, Functional Interfaces, Closures)

## 🏗️ Implementation Details
- **ThinkingBoardApp**: Core runtime controller managing the shared data collection and execution tasks.

## 📋 Expected result
```text
=== Shared Thinking Board Status ===
Initial Board State: []
Executing Digital Assistant Task...
Final Board State: [Hello]
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_502/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── ThinkingBoardApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.ArrayList;
import java.util.List;

public class ThinkingBoardApp {

    public static void main(String[] args) {

        List<String> words = new ArrayList<>();

        System.out.println("=== Shared Thinking Board Status ===");
        System.out.println("Initial Board State: " + words);

        Runnable addGreetingTask = () -> words.add("Hello");

        System.out.println("Executing Digital Assistant Task...");

        addGreetingTask.run();

        System.out.println("Final Board State: " + words);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
