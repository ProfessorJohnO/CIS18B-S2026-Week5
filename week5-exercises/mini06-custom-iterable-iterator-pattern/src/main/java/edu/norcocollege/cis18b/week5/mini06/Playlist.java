package edu.norcocollege.cis18b.week5.mini06;

import java.util.*;

public class Playlist implements Iterable<PlaylistItem> {
    private final List<PlaylistItem> items = new ArrayList<>();
    
    public void add(PlaylistItem item) {
        items.add(item);
    }
    
    public int size() {
        return items.size();
    }
    
    public boolean isEmpty() {
        return items.isEmpty();
    }
    
    @Override
    public Iterator<PlaylistItem> iterator() {
        return new InsertionOrderIterator();
    }
    
    public Iterator<PlaylistItem> priorityIterator() {
        return new PriorityOrderIterator();
    }
    
    public Iterator<PlaylistItem> reverseIterator() {
        return new ReverseOrderIterator();
    }
    
    // Insertion Order Iterator (Default)
    private class InsertionOrderIterator implements Iterator<PlaylistItem> {
        private int currentIndex = 0;
        
        @Override
        public boolean hasNext() {
            return currentIndex < items.size();
        }
        
        @Override
        public PlaylistItem next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more items");
            }
            return items.get(currentIndex++);
        }
    }
    
    // Priority Order Iterator (Highest first)
    private class PriorityOrderIterator implements Iterator<PlaylistItem> {
        private final List<PlaylistItem> sortedItems;
        private int currentIndex = 0;
        
        public PriorityOrderIterator() {
            sortedItems = new ArrayList<>(items);
            sortedItems.sort(Comparator.comparingInt(PlaylistItem::getPriority).reversed());
        }
        
        @Override
        public boolean hasNext() {
            return currentIndex < sortedItems.size();
        }
        
        @Override
        public PlaylistItem next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more items");
            }
            return sortedItems.get(currentIndex++);
        }
    }
    
    // Reverse Order Iterator
    private class ReverseOrderIterator implements Iterator<PlaylistItem> {
        private int currentIndex = items.size() - 1;
        
        @Override
        public boolean hasNext() {
            return currentIndex >= 0;
        }
        
        @Override
        public PlaylistItem next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more items");
            }
            return items.get(currentIndex--);
        }
    }
}
