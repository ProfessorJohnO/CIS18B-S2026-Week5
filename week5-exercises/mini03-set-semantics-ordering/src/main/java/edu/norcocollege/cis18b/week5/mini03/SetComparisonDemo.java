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
        // With CASE_INSENSITIVE_ORDER, "Queue" and "queue" compare as equal, so TreeSet keeps
        // only the first one added and treats the second as a duplicate. Comparator choice
        // directly determines what the set considers a duplicate — two logically-identical
        // strings may be separate entries under natural order but collapsed into one under
        // a case-insensitive comparator.

        Set<String> customOrder = new TreeSet<>(Comparator.comparingInt(String::length).thenComparing(String::compareTo));
        customOrder.addAll(tags);
        System.out.println("TreeSet (custom comparator - by length then alpha): " + customOrder);
    }
}