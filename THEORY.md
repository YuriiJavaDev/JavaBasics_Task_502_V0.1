## Closures in Java: Features.

### 1. Introduction to Closures

**A closure** is a function (or function object) that not only uses its parameters but also "remembers" variables from the surrounding context where it was created. Simply put, if a lambda expression or anonymous class inside a method uses variables from that method, it becomes a closure.

#### A Quick Example

```java
public class ClosureDemo {
    public static void main(String[] args) {
        String greeting = "Hello, ";
        Runnable sayHello = () -> System.out.println(greeting + "world!");
        sayHello.run(); // Prints: Hello, world!
    }
}
```

Here, the lambda has "captured" the greeting variable from the outer method and uses it internally. That's a closure!

### 2. Effectively final variables: what are they and why?

In Java, lambda expressions (and anonymous classes) can only use variables from an outer method that are declared final or that are not modified after initialization. Such variables are called **effectively final**.

#### Why is this?

This restriction is due to the fact that a lambda expression can be called after the method in which it was created has completed. If the variable could be modified, confusion would arise: which version of the variable should be used? To avoid surprises, Java requires that the variable be immutable (or at least appear to be immutable).

**Example: Correct Usage**

```java
public static void main(String[] args) {
    int number = 42; // number is effectively final
    Runnable r = () -> System.out.println(number);
    r.run(); // 42
}
```

**Example: attempting to modify a variable after use**

```java
public static void main(String[] args) {
    int number = 42;
    Runnable r = () -> System.out.println(number);
    number++; // ERROR: variable number must be final or effectively final
    r.run();
}
```

The compiler will return an error: Variable used in lambda expression must be final or effectively final.

**Effectively final is...** a variable that is assigned exactly once and does not change. You don't have to write final; the compiler will guess.

### 3. How do lambda expressions capture variables?

When you write a lambda that uses an outer variable, Java "packages" that variable along with the lambda. Even if the method where the lambda was created has already returned, the variable doesn't disappear—it lives inside the closure.

#### Illustration: Lambda "remembers" a variable

```java
public static Runnable createGreeter(String name) {
    // name is a method parameter, it will be captured by the lambda
    return () -> System.out.println("Hello, " + name + "!");
}

public static void main(String[] args) {
    Runnable greeter = createGreeter("Vasya");
    greeter.run(); // Hello, Vasya!
}
```

Here, the variable name no longer exists on the main method stack, but greeter still "remembers" its value.

#### How is this implemented internally?

The Java compiler creates a special helper object (also called a "capture/display class") that stores all captured variables. The lambda expression becomes an object that holds a reference to this "container" of variables.

### 4. Closure Example: Returning a Function Using a Variable

Let's write a function that returns a lambda using a variable from its context:

```java
import java.util.function.IntSupplier;

public class ClosureFactory {
    public static IntSupplier makeAdder(int x) {
        // x is captured by the lambda
        return () -> x + 10;
    }
    
    public static void main(String[] args) {
        IntSupplier adder = makeAdder(5);
        System.out.println(adder.getAsInt()); // 15
    }
}
```

Here, the variable x has already been "moved" from the method stack, but the lambda can still use it.

### 5. Why can't captured variables be modified?

```java
public static void main(String[] args) {
    int base = 100;
    Runnable printer = () -> System.out.println(base);
    base = 200; // ERROR!
    printer.run();
}
```

The compiler won't let you do this. If we could change base, it would be unclear which version of the variable to use in the lambda: the old or the new one. That's why Java prohibits changing local variables captured by a lambda.

#### What can be used in a lambda?

- Local variables that don't change after initialization (effectively final).
- Class fields (both static and non-static) can be changed, but this is a different mechanism (accessing the state of the object), not capturing a local variable.

### 6. Comparison with Anonymous Classes

Before lambda expressions were introduced in Java, closures could be created using anonymous classes:

```java
public static void main(String[] args) {
    String word = "Java";
    Runnable r = new Runnable() {
        public void run() {
            System.out.println(word);
        }
    };
    r.run(); // Java
}
```

The rules are the same: the word variable must be final or effectively final.

**Difference: this scope**

- In an anonymous class, this refers to the anonymous class instance.
- In a lambda expression, this refers to an external object (for example, the current class instance).

### 7. Closures and Class Fields

If a lambda uses a class field, it is not "capturing a local variable" in the strict sense—the field is always accessible and can be modified.

```java
public class Counter {
    private int count = 0;
    
    public Runnable makeCounter() {
        return () -> {
            count++;
            System.out.println("Counter: " + count);
        };
    }
    
    public static void main(String[] args) {
        Counter c = new Counter();
        Runnable r = c.makeCounter();
        r.run(); // Counter: 1
        r.run(); // Counter: 2
    }
}
```

### 8. Common Mistakes and Features of Closures in Java

**Error №1: Attempting to modify a variable captured by a lambda.** The most common mistake is attempting to modify a local variable after it has been used in a lambda. The compiler will report: Variable used in lambda expression must be final or effectively final.

**Error №2: Expecting a variable to be "frozen."** In Java, a captured variable is not a copy of the value, but a reference to the original when it comes to a class field. If the class field changes, the lambda will see the new value. However, local variables in a lambda must be effectively final.

**Error №3: Expecting a lambda to create a new scope for this.** In a lambda, this is the outer object (the container class). In an anonymous class, this is the anonymous class itself.

**Error №4: Using mutable objects.** If you capture a reference to a mutable object (such as a list), you can change its contents inside the lambda, even if the variable itself is effectively final:

```java
public static void main(String[] args) {
    java.util.List<String> list = new java.util.ArrayList<>();
        Runnable r = () -> list.add("Hello");
        r.run();
        System.out.println(list); // [Hello]
}
```

Here, the list variable doesn't change (we don't do list = ...), but the object inside it does.
