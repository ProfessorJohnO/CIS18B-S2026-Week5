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

        // Reflection: built-in iteration (enhanced for-loop or stream) is enough when you only
        // need one traversal order that matches the collection's natural order — for example,
        // a plain ArrayList of tasks iterated front-to-back. A custom Iterable adds value when
        // the domain model needs to expose multiple, semantically-named traversal strategies
        // (insertion order vs. priority order here) so callers can choose the right view without
        // having to sort or filter the data themselves.
    }

    static List<String> titles(Iterator<PlaylistItem> iterator) {
        List<String> titles = new ArrayList<>();
        while (iterator.hasNext()) {
            titles.add(iterator.next().getTitle());
        }
        return titles;
    }
}