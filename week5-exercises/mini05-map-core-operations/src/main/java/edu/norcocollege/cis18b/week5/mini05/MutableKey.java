package edu.norcocollege.cis18b.week5.mini05;

import java.util.HashMap;
import java.util.List;
import java.ultil.Map;

public class MutableKey {
    // class variable
    private String key;
    // constructor
    public MutableKey(String key) {
        this.key = key;
    }
    // toString method
    public String toString() {
        return key;
    }
    // boolean to return true if this equals the object and false if this is an instance of the constructor
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        } 
        if (!(other instanceof MutableKey)) {
            return false;
        }
        return key.equals(((MutableKey) other).key);
    }
    // key hashcode
    public int hashcode() {
        return key.hashcode();
    }
}