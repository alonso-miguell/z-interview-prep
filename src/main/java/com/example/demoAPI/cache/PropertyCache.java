package com.example.demoAPI.cache;

public interface PropertyCache<K, V> {

    V getValue(K key);
    void putValue(K key, V value);
    void invalidate(K key);

}
