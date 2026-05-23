### Imagine you're creating a shared "thinking board" for a team of digital assistants. Each assistant can add their thoughts to this shared collection. Now you need to program one such assistant to add their default greeting—"Hello"—to this board. It's important that everyone shares the board, and all changes to it are immediately visible.

#### Create a dynamic list of strings named words, which will serve as your "thinking board." Then, program a small "action" (a Runnable lambda expression) that, when called, simply adds the string "Hello" to the words list. Once this "action" is defined, "run" it by calling its run() method. Finally, to verify that the "thought" was successfully added, print the current contents of the "thinking board" (words). Your program should display: [Hello].

```java
import java.util.ArrayList;
import java.util.List;

public class ThinkingBoardApp {
    public static void main(String[] args) {
        // Create a dynamic list of strings—our shared "thought board"
        List<String> words = new ArrayList<>();
        
        // Lambda expression of type Runnable.
        
        // Run an action
        
        // Display the contents of the list. Expected result: [Hello]
    }
}
```
