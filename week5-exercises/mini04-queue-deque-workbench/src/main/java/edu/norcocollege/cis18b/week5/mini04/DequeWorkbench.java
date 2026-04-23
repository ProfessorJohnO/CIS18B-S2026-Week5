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

        // Extension Challenge
        helpDesk.addFirst("Extension challenge!");

        /*
            The workflow semantics change by prioritizing thw last addFirst and then the other(s),
             if any, thus creaing a priority queue.
        */

        while (!helpDesk.isEmpty()) {
            System.out.println("FIFO processed: " + helpDesk.removeFirst());
        }
    }

    private static void runLifoDemo() {
        Deque<String> undoStack = new ArrayDeque<>();

        undoStack.push("rename file");
        undoStack.push("insert checkpoint");
        // New stack action
        undoStack.push("Change to MLA format.");

        while (!undoStack.isEmpty()) {
            System.out.println("Undo popped: " + undoStack.pop());
        }

        // TODO: Add one more stack action and show the updated LIFO behavior.
        /*
            The legacy stack is not the preferred solution because it extends 
            vector which is synchronized and slower, as well as giving less actions,
            while deque is faster and uses iterator functions and is not thread safe.
        */
    }
}