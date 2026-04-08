package edu.norcocollege.cis18b.week5.mini02;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class AgendaEditor {

    public static void main(String[] args) {
        List<String> agenda = new ArrayList<>(List.of("Intro", "Demo", "Optional", "Quiz"));

        System.out.println("=" .repeat(50));
        System.out.println("AGENDA EDITOR WITH LISTITERATOR");
        System.out.println("=" .repeat(50));
        System.out.println("Original agenda: " + agenda);
        System.out.println();

        applyEdits(agenda);
        
        System.out.println("After edits:");
        System.out.println("  Forward: " + agenda);

        printReverse(agenda);
        
        System.out.println("\n" + "=" .repeat(50));
        System.out.println("ListIterator Benefits:");
        System.out.println("  • Allows safe modification during iteration");
        System.out.println("  • Supports bidirectional traversal");
        System.out.println("  • Provides set() and add() methods for in-place updates");
        System.out.println("  • Prevents ConcurrentModificationException");
        System.out.println("=" .repeat(50));
    }

    /**
     * Applies edits to the agenda using ListIterator for safe mutation.
     * - Replaces "Demo" with "Live Demo"
     * - Adds "Reflection" after "Live Demo"
     * - Removes any item labeled "Optional"
     * 
     * Using ListIterator instead of index-based loops or enhanced for loops
     * prevents ConcurrentModificationException and provides cleaner code.
     */
    static void applyEdits(List<String> agenda) {
        ListIterator<String> iterator = agenda.listIterator();

        while (iterator.hasNext()) {
            String step = iterator.next();
            System.out.println("  Processing: " + step);

            if ("Demo".equals(step)) {
                iterator.set("Live Demo");
                System.out.println("    → Changed 'Demo' to 'Live Demo'");
                iterator.add("Reflection");
                System.out.println("    → Added 'Reflection' after 'Live Demo'");
            }
            
            // Remove any item labeled "Optional" using iterator-safe mutation
            if ("Optional".equals(step)) {
                iterator.remove();
                System.out.println("    → Removed 'Optional'");
            }
        }
        System.out.println();
    }

    /**
     * Prints the agenda in reverse order using ListIterator.
     * Uses ListIterator starting from the end (index = size()).
     * 
     * Why ListIterator is better than index-based reverse loop:
     * 1. More readable and expressive
     * 2. Can be extended to modify during reverse traversal
     * 3. Consistent API with forward traversal
     */
    static void printReverse(List<String> agenda) {
        // Create a ListIterator starting at the end (index = size)
        ListIterator<String> reverseIterator = agenda.listIterator(agenda.size());
        
        System.out.print("  Reverse: [");
        
        while (reverseIterator.hasPrevious()) {
            String item = reverseIterator.previous();
            System.out.print(item);
            
            // Add comma and space if there are more items
            if (reverseIterator.hasPrevious()) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}