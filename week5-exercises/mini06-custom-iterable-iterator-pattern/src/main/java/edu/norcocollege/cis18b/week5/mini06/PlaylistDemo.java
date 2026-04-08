package edu.norcocollege.cis18b.week5.mini06;

import java.util.*;

public class PlaylistDemo {
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("CUSTOM ITERABLE AND ITERATOR PATTERN");
        System.out.println("============================================================\n");
        
        Playlist playlist = new Playlist();
        playlist.add(new PlaylistItem("Intro", 1));
        playlist.add(new PlaylistItem("Demo", 2));
        playlist.add(new PlaylistItem("Quiz", 3));
        playlist.add(new PlaylistItem("Review", 5));
        playlist.add(new PlaylistItem("Final Exam", 5));
        
        System.out.println("Playlist contains " + playlist.size() + " items\n");
        
        // Strategy 1: Insertion Order
        System.out.println("--- Strategy 1: Insertion Order (Default) ---");
        System.out.println("Default order: " + titles(playlist.iterator()));
        System.out.println();
        
        // Strategy 2: Priority Order
        System.out.println("--- Strategy 2: Priority Order (Highest First) ---");
        System.out.println("Priority order: " + titles(playlist.priorityIterator()));
        System.out.println();
        
        // Strategy 3: Reverse Order
        System.out.println("--- Strategy 3: Reverse Order ---");
        System.out.println("Reverse order: " + titles(playlist.reverseIterator()));
        System.out.println();
        
        System.out.println("============================================================");
        System.out.println("REFLECTION: When to use custom iterators");
        System.out.println("============================================================");
        System.out.println("Built-in iteration is enough when:");
        System.out.println("  - Only one traversal order is needed");
        System.out.println("  - Working with standard collections directly");
        System.out.println();
        System.out.println("Custom iterators are justified when:");
        System.out.println("  - Multiple traversal strategies are needed ✓");
        System.out.println("  - Domain-specific ordering rules exist ✓");
        System.out.println("  - Need to hide internal data structures ✓");
        System.out.println("============================================================");
    }
    
    static List<String> titles(Iterator<PlaylistItem> iterator) {
        List<String> titles = new ArrayList<>();
        while (iterator.hasNext()) {
            titles.add(iterator.next().getTitle());
        }
        return titles;
    }
}
