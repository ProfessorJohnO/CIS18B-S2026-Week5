package edu.norcocollege.cis18b.week5.mini05;

import java.util.HashMap;
import java.util.Map;

public class EnrollmentMapDemo {

    public static void main(String[] args) {
        System.out.println("\n=== ENROLLMENT MAP DEMO ===\n");
        
        Map<String, Integer> enrollment = new HashMap<>();
        
        // Add data
        enrollment.put("CIS-101", 30);
        enrollment.put("CIS-102", 28);
        enrollment.put("CIS-103", 25);
        
        System.out.println("Initial: " + enrollment);
        
        // Basic operations
        enrollment.put("CIS-101", 32);
        enrollment.remove("CIS-103");
        System.out.println("After update/remove: " + enrollment);
        
        // Lambda operations
        enrollment.merge("CIS-101", 2, Integer::sum);
        System.out.println("After merge (+2): " + enrollment);
        
        enrollment.compute("CIS-102", (k, v) -> v + 3);
        System.out.println("After compute (+3): " + enrollment);
        
        enrollment.computeIfAbsent("CIS-104", k -> 15);
        System.out.println("After computeIfAbsent: " + enrollment);
        
        // forEach with lambda
        System.out.println("\nFinal enrollment (forEach):");
        enrollment.forEach((course, count) -> 
            System.out.println("  " + course + " → " + count + " students"));
        
        // Immutable map
        Map<String, Integer> defaults = Map.of("maxCapacity", 35, "waitlistCap", 10);
        System.out.println("\nImmutable config: " + defaults);
        
        // Mutable key hazard
        System.out.println("\n⚠️ Mutable Key Hazard:");
        System.out.println("  Using mutable objects as keys can cause memory leaks!");
        System.out.println("  Always use immutable keys like String for HashMaps.");
    }
}