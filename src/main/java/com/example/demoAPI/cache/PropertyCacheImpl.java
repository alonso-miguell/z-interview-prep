package com.example.demoAPI.cache;


import java.util.concurrent.ConcurrentHashMap;



public class PropertyCacheImpl implements PropertyCache< Integer, CacheEntry> {

//    PropertyRepository propertyRepository;

    ConcurrentHashMap<Integer, CacheEntry> cacheMap;
    final int TTL=3000;

    public PropertyCacheImpl(){
//        this.propertyRepository= propertyRepository;
        this.cacheMap = new ConcurrentHashMap<>();
    }




    @Override
    public CacheEntry getValue(Integer id) {
        CacheEntry cacheEntry= this.cacheMap.get(id);
//        if(cacheEntry==null){
//            System.out.println("adding entry");
//            CacheEntry refreshedCacheEntry= new CacheEntry(this.propertyRepository.findPropertyById(id), TTL);
//            this.putValue(id, refreshedCacheEntry, TTL);
//            return refreshedCacheEntry;
//        }
//
//        if(System.currentTimeMillis() > cacheEntry.expiration) {
//            this.invalidate(id);
//            CacheEntry refreshedCacheEntry= new CacheEntry(this.propertyRepository.findPropertyById(id), TTL);
//            this.putValue(id, refreshedCacheEntry, TTL);
//            return refreshedCacheEntry;
//        }
//        else{
            System.out.println("read from cache");
//        }

        return cacheEntry;
    }

    @Override
    public void putValue(Integer id, CacheEntry value) {
//        value.expiration=System.currentTimeMillis() + TTL;
        this.cacheMap.putIfAbsent(id, value);

    }

    @Override
    public void invalidate(Integer id) {
        System.out.println("element "+id+" invalidated!!");
        this.cacheMap.remove(id);
    }

}
