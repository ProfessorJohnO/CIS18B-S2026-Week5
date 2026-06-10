package edu.norcocollege.cis18b.week5.mini05;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EnrollmentMapDemo {

    public static void main(String[] args) {

        Map<String, Integer> enrollment = new HashMap<>();

        enrollment.put("SEC-101", 30);
        enrollment.put("SEC-102", 28);
        enrollment.put("SEC-099", 12);

        // Core map lifecycle operations
        enrollment.put("SEC-101", 32);
        enrollment.remove("SEC-099");

        // Lambda-based updates
        enrollment.merge("SEC-101", 1, Integer::sum);
        enrollment.compute("SEC-102", (key, value) -> value == null ? 1 : value + 2);
        enrollment.replace("SEC-102", enrollment.get("SEC-102"), 28);

        enrollment.forEach((section, count) ->
                System.out.println(section + " -> " + count));

        System.out.println("Removed SEC-099");
        System.out.println("Updated with merge/compute operations.");

        Map<String, Integer> defaults = Map.of(
                "retryLimit", 3,
                "waitlistCap", 10
        );

        System.out.println("Defaults: " + defaults);

        Map<String, List<String>> departments = new HashMap<>();

        departments.computeIfAbsent("CIS", key -> new java.util.ArrayList<>())
                .add("SEC-101");

        departments.computeIfAbsent("CIS", key -> new java.util.ArrayList<>())
                .add("SEC-102");

        System.out.println("Grouped sections: " + departments);

        // TODO: Demonstrate and explain why mutable keys are hazardous in hash-based maps.

        System.out.println("\n--- Mutable Key Hazard Demo ---");

        class StudentKey {
            String id;
            int year;

            StudentKey(String id, int year) {
                this.id = id;
                this.year = year;
            }

            @Override
            public int hashCode() {
                return id.hashCode() + year;
            }

            @Override
            public boolean equals(Object obj) {
                if (!(obj instanceof StudentKey)) return false;
                StudentKey other = (StudentKey) obj;
                return this.id.equals(other.id) && this.year == other.year;
            }

            @Override
            public String toString() {
                return id + "-" + year;
            }
        }

        Map<StudentKey, String> map = new HashMap<>();

        StudentKey key = new StudentKey("S1", 2025);

        map.put(key, "Alice");

        System.out.println("Before mutation lookup: " + map.get(key));

        // mutate key AFTER insertion (dangerous)
        key.year = 2026;

        System.out.println("After mutation lookup: " + map.get(key));
        System.out.println("Raw map contents: " + map);

        System.out.println("""
                Mutable keys are dangerous in HashMap because changing fields used in
                hashCode() or equals() breaks the map’s ability to locate entries.
                The entry still exists internally but becomes unreachable.
                """);
    }
}