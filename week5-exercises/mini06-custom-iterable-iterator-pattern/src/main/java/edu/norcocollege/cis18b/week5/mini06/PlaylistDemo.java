package edu.norcocollege.cis18b.week5.mini06;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PlaylistDemo {

    public static void main(String[] args) {

        Playlist playlist = new Playlist();

        playlist.add(new PlaylistItem("Intro", 1));
        playlist.add(new PlaylistItem("Demo", 2));
        playlist.add(new PlaylistItem("Quiz", 3));

        System.out.println("Default order: " + titles(playlist.iterator()));
        System.out.println("Priority order: " + titles(playlist.priorityIterator()));
        System.out.println("Reverse order: " + titles(playlist.reverseIterator()));

        /*
         Reflection:
         Built-in iteration is enough when there is only one natural traversal order
         (like insertion order in a simple list). Custom iterators are useful when
         the same data needs different views (priority order, reverse order, filtered order)
         without exposing or modifying the underlying structure.
        */
    }

    static List<String> titles(Iterator<PlaylistItem> iterator) {
        List<String> titles = new ArrayList<>();
        while (iterator.hasNext()) {
            titles.add(iterator.next().getTitle());
        }
        return titles;
    }
}