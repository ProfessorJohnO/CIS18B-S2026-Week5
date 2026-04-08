package edu.norcocollege.cis18b.week5.mini04;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeWorkbench {

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("QUEUE AND DEQUE WORKBENCH");
        System.out.println("Demonstrating FIFO and LIFO with ArrayDeque");
        System.out.println("============================================================\n");
        
        runFifoDemo();
        System.out.println();
        runLifoDemo();
        
        System.out.println("\n============================================================");
        System.out.println("Why ArrayDeque is preferred over legacy Stack:");
        System.out.println("============================================================");
        System.out.println("• Stack extends Vector (legacy, synchronized - slower)");
        System.out.println("• ArrayDeque is faster, more memory efficient");
        System.out.println("• ArrayDeque can be used as both Queue AND Stack");
        System.out.println("• ArrayDeque provides O(1) operations for push/pop");
        System.out.println("============================================================");
    }

    private static void runFifoDemo() {
        System.out.println("--- FIFO: Queue Behavior (Help Desk Tickets) ---");
        Deque<String> helpDesk = new ArrayDeque<>();

        // Add to back of queue (FIFO)
        helpDesk.addLast("import roster");
        helpDesk.addLast("email reminder");
        helpDesk.addFirst("urgent outage"); // Priority - goes to front
        
        System.out.println("Queue contents: " + helpDesk);
        System.out.println("Processing in FIFO order:");

        while (!helpDesk.isEmpty()) {
            System.out.println("  FIFO processed: " + helpDesk.removeFirst());
        }
    }

    private static void runLifoDemo() {
        System.out.println("--- LIFO: Stack Behavior (Undo Operations) ---");
        Deque<String> undoStack = new ArrayDeque<>();

        // Push onto stack (LIFO)
        System.out.println("User actions (pushed to stack):");
        undoStack.push("rename file");
        System.out.println("  → Pushed: rename file");
        undoStack.push("insert checkpoint");
        System.out.println("  → Pushed: insert checkpoint");
        
        // TODO completed: Added one more stack action
        undoStack.push("delete temporary files");
        System.out.println("  → Pushed: delete temporary files");
        
        System.out.println("\nStack contents (top to bottom): " + undoStack);
        System.out.println("Undo operations (LIFO order - most recent first):");

        int undoCount = 1;
        while (!undoStack.isEmpty()) {
            System.out.println("  Undo " + undoCount++ + ": " + undoStack.pop());
        }
        
        System.out.println("\nAll actions undone. Stack is empty: " + undoStack.isEmpty());
    }
}