package com.example.demoAPI.cache;

import com.example.demoAPI.entity.Property;

public class CacheEntry{
    public long expiration;
    public Property property;

    public CacheEntry(Property property, long ttl){
        this.property= property;
        this.expiration= System.currentTimeMillis() + ttl;
    }
}
