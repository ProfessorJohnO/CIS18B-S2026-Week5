package edu.norcocollege.cis18b.week5.mini01;

import java.util.List;

public class CollectionSelectionClinic {

    private static class Scenario {
        private final String name;
        private final String bestChoice;
        private final String why;
        private final String implementationHint;

        Scenario(String name, String bestChoice, String why, String implementationHint) {
            this.name = name;
            this.bestChoice = bestChoice;
            this.why = why;
            this.implementationHint = implementationHint;
        }
    }

    public static void main(String[] args) {
        List<Scenario> scenarios = List.of(
            // Scenario 1: Attendance tracking - duplicates and order matter
            new Scenario("Attendance log", "List", 
                "Duplicates and arrival order both matter - same student can be marked present multiple times and chronological order is important.", 
                "ArrayList"),
            
            // Scenario 2: Unique course codes - uniqueness matters
            new Scenario("Unique course codes", "Set", 
                "Duplicates should be rejected automatically - each course code can only appear once in the system.", 
                "LinkedHashSet"),
            
            // Scenario 3: Student score lookup - key-value pairs needed
            new Scenario("Student score lookup by ID", "Map", 
                "Key-based lookup is the core operation - need to find a student's score quickly using their ID as the key.", 
                "HashMap"),
            
            // Scenario 4: Help desk ticket processing - FIFO behavior
            new Scenario("Help desk intake", "Queue", 
                "First ticket in should be processed first - fair FIFO processing ensures no ticket gets starved.", 
                "ArrayDeque"),
            
            // Scenario 5: Undo/Redo operations - LIFO behavior
            new Scenario("Undo operations", "Deque", 
                "LIFO behavior is needed for undo functionality - most recent action should be undone first.", 
                "ArrayDeque"),
            
            // Added Scenario 6: Browser history navigation - custom domain scenario
            new Scenario("Browser history (back/forward buttons)", "Deque", 
                "Need LIFO access for back button navigation (most recent page first) plus ability to add/remove from both ends for forward navigation. Deque provides the flexibility for both stack and queue operations.", 
                "ArrayDeque")
        );

        System.out.println("=" .repeat(60));
        System.out.println("COLLECTION SELECTION CLINIC");
        System.out.println("Choosing the right collection for each scenario");
        System.out.println("=" .repeat(60));
        System.out.println();

        for (int i = 0; i < scenarios.size(); i++) {
            Scenario scenario = scenarios.get(i);
            System.out.println("Scenario " + (i + 1) + ": " + scenario.name);
            System.out.println("┌" + "─".repeat(58) + "┐");
            System.out.println("│ Best choice: " + String.format("%-46s", scenario.bestChoice) + "│");
            System.out.println("│ Why: " + String.format("%-51s", scenario.why.length() > 48 ? 
                scenario.why.substring(0, 48) + "..." : scenario.why) + "│");
            System.out.println("│ Implementation: " + String.format("%-42s", scenario.implementationHint) + "│");
            System.out.println("└" + "─".repeat(58) + "┘");
            System.out.println();
        }

        // Additional explanation about interface vs implementation
        System.out.println("=" .repeat(60));
        System.out.println("KEY INSIGHTS");
        System.out.println("=" .repeat(60));
        System.out.println("• Programming to the INTERFACE (List, Set, Map, Queue, Deque)");
        System.out.println("  allows flexibility to change implementations later.");
        System.out.println();
        System.out.println("• The IMPLEMENTATION (ArrayList, HashMap, etc.) affects");
        System.out.println("  performance characteristics and ordering guarantees.");
        System.out.println();
        System.out.println("• Map is separate from Collection interface because key-value");
        System.out.println("  pairs have different semantics than single elements.");
    }
}