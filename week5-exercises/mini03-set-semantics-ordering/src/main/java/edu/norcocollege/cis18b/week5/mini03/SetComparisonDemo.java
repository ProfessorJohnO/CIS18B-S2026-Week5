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

        Set<String> hashSet = new HashSet<>(tags);
        Set<String> linkedHashSet = new LinkedHashSet<>(tags);
        Set<String> treeSet = new TreeSet<>(tags);

        System.out.println("HashSet: " + hashSet);
        System.out.println("LinkedHashSet: " + linkedHashSet);
        System.out.println("TreeSet: " + treeSet);

        Set<String> caseInsensitive = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        caseInsensitive.addAll(tags);
        System.out.println("TreeSet (case-insensitive): " + caseInsensitive);

        // TODO: Replace with your own comparator (e.g., by length then alphabetically).
        Set<String> customOrder = new TreeSet<>(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        customOrder.addAll(tags);
        System.out.println("TreeSet (custom comparator): " + customOrder);

        System.out.println();
        System.out.println("Hashset is a quick general use with no specific order or duplicates.");
        System.out.println();
        System.out.println("LinkedHashSet gives the order given, but no duplicates.");
        System.out.println();
        System.out.println("The first TreeSet is alphabetical, while prioritizing uppercase first and no duplicates");
        System.out.println();
        System.out.println("The caseInsensitive TreeSet prioritized alphabetically and in the order given, thus skipping duplicates and same words regardless of letter case.");
        System.out.println();
        System.out.println("The last customOrder TreeSet went with the length of the words and then alphabetically, as well as skipping duplicates, but was not case insensitive and prioritized uppercase letter(s).");
        System.out.println();
    }
}