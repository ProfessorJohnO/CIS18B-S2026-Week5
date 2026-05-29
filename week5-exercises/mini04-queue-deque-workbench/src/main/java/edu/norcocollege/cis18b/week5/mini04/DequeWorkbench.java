package edu.norcocollege.cis18b.week5.mini04;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeWorkbench {

    public static void main(String[] args) {
        runFifoDemo();
        runLifoDemo();
    }

    private static void runFifoDemo() {
        Deque<String> helpDesk = new ArrayDeque<>();

        helpDesk.addLast("import roster");
        helpDesk.addLast("email reminder");
        helpDesk.addFirst("urgent outage");

        System.out.println("FIFO queue: " + helpDesk);

        while (!helpDesk.isEmpty()) {
            System.out.println("FIFO processed: " + helpDesk.removeFirst());
        }
    }

    private static void runLifoDemo() {
        Deque<String> undoStack = new ArrayDeque<>();

        undoStack.push("rename file");
        undoStack.push("insert checkpoint");
        undoStack.push("delete paragraph");

        System.out.println("LIFO stack: " + undoStack);

        while (!undoStack.isEmpty()) {
            System.out.println("Undo popped: " + undoStack.pop());
        }

        System.out.println(
            "ArrayDeque is preferred over legacy Stack because it is faster and more flexible."
        );
    }
}
