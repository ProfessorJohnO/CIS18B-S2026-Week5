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

        while (!helpDesk.isEmpty()) {
            System.out.println("FIFO processed: " + helpDesk.removeFirst());
        }
    }

    private static void runLifoDemo() {
        // Legacy java.util.Stack extends Vector, which is synchronized on every operation,
        // making it slower than needed. It also exposes random-access methods that break
        // the stack abstraction. ArrayDeque is unsynchronized, faster, and only exposes
        // push/pop/peek — the correct Deque API for LIFO work.
        Deque<String> undoStack = new ArrayDeque<>();

        undoStack.push("rename file");
        undoStack.push("insert checkpoint");
        undoStack.push("delete selection");

        System.out.println("Undo stack before pops: " + undoStack);

        while (!undoStack.isEmpty()) {
            System.out.println("Undo popped: " + undoStack.pop());
        }
    }
}
