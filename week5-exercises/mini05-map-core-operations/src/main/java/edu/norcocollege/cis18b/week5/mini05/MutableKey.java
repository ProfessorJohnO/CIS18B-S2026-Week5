package edu.norcocollege.cis18b.week5.mini05;

import java.util.HashMap;
import java.util.List;
import java.ultil.Map;

public class MutableKey {

    private String key;

    public MutableKey(String key) {
        this.key = key;
    }

    public String toString() {
        return key;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        } 
        if (!(other instanceof MutableKey)) {
            return false;
        }
        return key.equals(((MutableKey) other).key);
    }

    public int hashcode() {
        return key.hashcode();
    }

}