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

        // TODO: Add a brief reflection in your submission about when built-in iteration would be enough.
        System.out.println();
        System.out.println("Alphabetical Order: " + titles(playlist.alphabeticallyIterator()));
        System.out.println();

        System.out.println("Iteration would be enough when you only want to view the contents of your list and/or collection and nothing else.");
        System.out.println();
    }

    static List<String> titles(Iterator<PlaylistItem> iterator) {
        List<String> titles = new ArrayList<>();
        while (iterator.hasNext()) {
            titles.add(iterator.next().getTitle());
        }
        return titles;
    }
}