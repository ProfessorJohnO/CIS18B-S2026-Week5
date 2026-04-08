package edu.norcocollege.cis18b.week5.mini05;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EnrollmentMapDemo {

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("MAP CORE OPERATIONS WITH LAMBDAS");
        System.out.println("============================================================\n");
        
        Map<String, Integer> enrollment = new HashMap<>();

        // Initial inserts
        enrollment.put("SEC-101", 30);
        enrollment.put("SEC-102", 28);
        enrollment.put("SEC-099", 12);
        System.out.println("Initial enrollment: " + enrollment);
        System.out.println();

        // Core map lifecycle operations
        enrollment.put("SEC-101", 32);  // Update existing
        enrollment.remove("SEC-099");    // Remove
        System.out.println("After put/remove operations: " + enrollment);
        System.out.println();

        // Lambda-based updates
        enrollment.merge("SEC-101", 1, Integer::sum);
        System.out.println("After merge (SEC-101 +1): " + enrollment.get("SEC-101"));
        
        enrollment.compute("SEC-102", (key, value) -> value == null ? 1 : value + 2);
        System.out.println("After compute (SEC-102 +2): " + enrollment.get("SEC-102"));
        
        enrollment.replace("SEC-102", enrollment.get("SEC-102"), 28);
        System.out.println("After replace (SEC-102 = 28): " + enrollment.get("SEC-102"));
        System.out.println();

        // Display final enrollment
        System.out.println("Final enrollment report:");
        enrollment.forEach((section, count) -> System.out.println(section + " -> " + count));
        System.out.println("Removed SEC-099");
        System.out.println("Updated with merge/compute operations.");
        System.out.println();

        // Immutable defaults map
        Map<String, Integer> defaults = Map.of("retryLimit", 3, "waitlistCap", 10);
        System.out.println("Defaults (immutable): " + defaults);
        
        // Demonstrate immutability
        try {
            defaults.put("newKey", 5);
        } catch (UnsupportedOperationException e) {
            System.out.println("  ✓ Immutable map cannot be modified: " + e.getMessage());
        }
        System.out.println();

        // Grouped sections using computeIfAbsent
        Map<String, List<String>> departments = new HashMap<>();
        departments.computeIfAbsent("CIS", key -> new ArrayList<>()).add("SEC-101");
        departments.computeIfAbsent("CIS", key -> new ArrayList<>()).add("SEC-102");
        departments.computeIfAbsent("MATH", key -> new ArrayList<>()).add("MATH-201");
        System.out.println("Grouped sections by department: " + departments);
        System.out.println();

        // TODO: Demonstrate and explain why mutable keys are hazardous in hash-based maps.
        System.out.println("============================================================");
        System.out.println("⚠️  MUTABLE KEY HAZARD DEMONSTRATION");
        System.out.println("============================================================");
        
        // Demonstrate mutable key problem
        Map<List<Integer>, String> badMap = new HashMap<>();
        List<Integer> mutableKey = new ArrayList<>(Arrays.asList(1, 2, 3));
        badMap.put(mutableKey, "This value is lost when key mutates!");
        
        System.out.println("Original map: " + badMap);
        System.out.println("Original key hashCode: " + mutableKey.hashCode());
        System.out.println("Lookup before mutation: " + badMap.get(mutableKey));
        
        // Mutate the key (changes hashCode)
        mutableKey.add(4);
        System.out.println("\nAfter mutating key (added 4):");
        System.out.println("New key hashCode: " + mutableKey.hashCode());
        System.out.println("Lookup after mutation: " + badMap.get(mutableKey) + " ← NOT FOUND!");
        System.out.println("Map still contains key? " + badMap.containsKey(mutableKey));
        System.out.println("Map size is still: " + badMap.size() + " (key is 'lost' in map)");
        
        System.out.println("\nEXPLANATION:");
        System.out.println("• HashMap uses hashCode() to determine bucket placement");
        System.out.println("• When a key's hashCode changes, the map cannot find it");
        System.out.println("• The entry still exists but is inaccessible");
        System.out.println("\nBEST PRACTICES:");
        System.out.println("✓ Use immutable keys (String, Integer, etc.)");
        System.out.println("✓ If using custom objects, make them immutable");
        System.out.println("✓ Never modify keys after adding to map");
        System.out.println("============================================================");
    }
}