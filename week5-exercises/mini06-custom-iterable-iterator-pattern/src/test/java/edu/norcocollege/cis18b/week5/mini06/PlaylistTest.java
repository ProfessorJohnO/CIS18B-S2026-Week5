package edu.norcocollege.cis18b.week5.mini06;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class PlaylistTest {
    private Playlist playlist;
    
    @BeforeEach
    void setUp() {
        playlist = new Playlist();
        playlist.add(new PlaylistItem("Intro", 1));
        playlist.add(new PlaylistItem("Demo", 3));
        playlist.add(new PlaylistItem("Quiz", 2));
        playlist.add(new PlaylistItem("Review", 5));
    }
    
    @Test
    void testInsertionOrderIterator() {
        Iterator<PlaylistItem> it = playlist.iterator();
        
        assertTrue(it.hasNext());
        assertEquals("Intro", it.next().getTitle());
        assertEquals("Demo", it.next().getTitle());
        assertEquals("Quiz", it.next().getTitle());
        assertEquals("Review", it.next().getTitle());
        assertFalse(it.hasNext());
    }
    
    @Test
    void testPriorityOrderIterator() {
        Iterator<PlaylistItem> it = playlist.priorityIterator();
        
        assertTrue(it.hasNext());
        assertEquals("Review", it.next().getTitle()); // priority 5
        assertEquals("Demo", it.next().getTitle());   // priority 3
        assertEquals("Quiz", it.next().getTitle());   // priority 2
        assertEquals("Intro", it.next().getTitle());  // priority 1
        assertFalse(it.hasNext());
    }
    
    @Test
    void testReverseOrderIterator() {
        Iterator<PlaylistItem> it = playlist.reverseIterator();
        
        assertTrue(it.hasNext());
        assertEquals("Review", it.next().getTitle());
        assertEquals("Quiz", it.next().getTitle());
        assertEquals("Demo", it.next().getTitle());
        assertEquals("Intro", it.next().getTitle());
        assertFalse(it.hasNext());
    }
    
    @Test
    void testEmptyPlaylist() {
        Playlist emptyPlaylist = new Playlist();
        
        Iterator<PlaylistItem> it = emptyPlaylist.iterator();
        assertFalse(it.hasNext());
        
        assertThrows(NoSuchElementException.class, () -> it.next());
    }
    
    @Test
    void testMultipleIteratorsIndependent() {
        Iterator<PlaylistItem> it1 = playlist.iterator();
        Iterator<PlaylistItem> it2 = playlist.iterator();
        
        assertEquals("Intro", it1.next().getTitle());
        assertEquals("Intro", it2.next().getTitle());
        assertEquals("Demo", it1.next().getTitle());
        assertEquals("Demo", it2.next().getTitle());
    }
    
    @Test
    void testSizeAndIsEmpty() {
        assertEquals(4, playlist.size());
        assertFalse(playlist.isEmpty());
        
        Playlist emptyPlaylist = new Playlist();
        assertEquals(0, emptyPlaylist.size());
        assertTrue(emptyPlaylist.isEmpty());
    }
}
