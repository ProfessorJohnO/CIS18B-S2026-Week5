package edu.norcocollege.cis18b.week5.mini05;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EnrollmentMapDemo {

    static class MutableKey {
        String key;

        MutableKey(String key) {
            this.key = key;
        }

        public int hashCode() {
            return key.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof MutableKey)) return false;
            return key.equals(((MutableKey) obj).key);
        }

        public String toString() {
            return key;
        }
    }

    public static void main(String[] args) {
        Map<String, Integer> enrollment = new HashMap<>();

        enrollment.put("SEC-101", 30);
        enrollment.put("SEC-102", 28);
        enrollment.put("SEC-099", 12);

        enrollment.put("SEC-101", 32);
        enrollment.remove("SEC-099");

        enrollment.merge("SEC-101", 1, Integer::sum);
        enrollment.compute("SEC-102", (key, value) -> value == null ? 1 : value + 2);
        enrollment.replace("SEC-102", enrollment.get("SEC-102"), 28);

        enrollment.forEach((section, count) -> System.out.println(section + " -> " + count));
        System.out.println("Removed SEC-099");
        System.out.println("Updated with merge/compute operations.");

        Map<String, Integer> defaults = Map.of("retryLimit", 3, "waitlistCap", 10);
        System.out.println("Defaults: " + defaults);

        Map<String, List<String>> departments = new HashMap<>();
        departments.computeIfAbsent("CIS", key -> new java.util.ArrayList<>()).add("SEC-101");
        departments.computeIfAbsent("CIS", key -> new java.util.ArrayList<>()).add("SEC-102");
        System.out.println("Grouped sections: " + departments);

        Map<MutableKey, String> map = new HashMap<>();
        MutableKey mk = new MutableKey("A");

        map.put(mk, "Value for A");
        System.out.println("Before mutation: " + map.get(mk));

        mk.key = "B";

        System.out.println("After mutation: " + map.get(mk));
        System.out.println("Map contents: " + map);
    }
}