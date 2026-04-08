package edu.norcocollege.cis18b.week5.mini03;

import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetComparisonDemo {

    public static void main(String[] args) {
        List<String> tags = List.of("queue", "stack", "map", "set", "stack", "Queue");

        System.out.println("============================================================");
        System.out.println("SET SEMANTICS AND ORDERING COMPARISON");
        System.out.println("============================================================\n");
        
        System.out.println("Source data: " + tags);
        System.out.println();

        // HashSet - no guaranteed order
        Set<String> hashSet = new HashSet<>(tags);
        System.out.println("HashSet: " + hashSet);
        System.out.println("  → No order guarantee, depends on hash codes");
        System.out.println("  → Fastest performance O(1) for add/contains/remove");
        System.out.println();

        // LinkedHashSet - maintains insertion order
        Set<String> linkedHashSet = new LinkedHashSet<>(tags);
        System.out.println("LinkedHashSet: " + linkedHashSet);
        System.out.println("  → Maintains insertion order (first occurrence only)");
        System.out.println("  → Slightly slower than HashSet but preserves order");
        System.out.println();

        // TreeSet - sorted order (natural ordering)
        Set<String> treeSet = new TreeSet<>(tags);
        System.out.println("TreeSet: " + treeSet);
        System.out.println("  → Sorted in natural (alphabetical) order");
        System.out.println("  → O(log n) performance, requires Comparable");
        System.out.println();

        // TreeSet with case-insensitive comparator
        Set<String> caseInsensitive = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        caseInsensitive.addAll(tags);
        System.out.println("TreeSet (case-insensitive): " + caseInsensitive);
        System.out.println("  → Case-insensitive alphabetical order");
        System.out.println("  → 'queue' and 'Queue' are considered duplicates!");
        System.out.println();

        // Custom comparator: by length first, then alphabetically
        Set<String> customOrder = new TreeSet<>(Comparator.comparingInt(String::length)
                .thenComparing(String::compareTo));
        customOrder.addAll(tags);
        System.out.println("TreeSet (custom comparator): " + customOrder);
        System.out.println("  → Ordered by string length (shortest first)");
        System.out.println("  → Then alphabetically within same length");
        System.out.println();

        System.out.println("============================================================");
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("============================================================");
        System.out.println("• HashSet: Fastest, NO order guarantee");
        System.out.println("• LinkedHashSet: Uniqueness + insertion order");
        System.out.println("• TreeSet: Uniqueness + sorted order");
        System.out.println("• NEVER rely on HashSet iteration order - it can change!");
        System.out.println("============================================================");
    }
}