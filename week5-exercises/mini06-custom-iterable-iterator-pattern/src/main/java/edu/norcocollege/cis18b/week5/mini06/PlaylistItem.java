package edu.norcocollege.cis18b.week5.mini06;

import java.util.Objects;

public class PlaylistItem {
    private final String title;
    private final int priority;
    
    public PlaylistItem(String title, int priority) {
        this.title = title;
        this.priority = Math.max(1, Math.min(5, priority));
    }
    
    public String getTitle() {
        return title;
    }
    
    public int getPriority() {
        return priority;
    }
    
    @Override
    public String toString() {
        return title + " (priority: " + priority + ")";
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PlaylistItem that = (PlaylistItem) o;
        return Objects.equals(title, that.title);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}
