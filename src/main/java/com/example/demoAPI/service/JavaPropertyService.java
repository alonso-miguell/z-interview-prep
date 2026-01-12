package com.example.demoAPI.service;

import com.example.demoAPI.cache.CacheEntry;
import com.example.demoAPI.cache.PropertyCache;
import com.example.demoAPI.dto.PropertyDto;
import com.example.demoAPI.entity.Property;
import com.example.demoAPI.repository.PropertyRepository;

public class JavaPropertyService {

    PropertyRepository propertyRepository;
    PropertyCache<Integer, CacheEntry> propertyCache;

    public JavaPropertyService(PropertyCache<Integer, CacheEntry> propertyCache, PropertyRepository propertyRepository){
        this.propertyCache=propertyCache;
        this.propertyRepository=propertyRepository;
    }

    public PropertyDto getPropertyDto(int id) {
        CacheEntry cacheEntry= propertyCache.getValue(id);
        if(cacheEntry==null){
            Property property=propertyRepository.findPropertyById(id);
            propertyCache.putValue(id,new CacheEntry(property, 3000));

            return PropertyDto.transformProperty(property);
        } else if (System.currentTimeMillis()> cacheEntry.expiration) {
            System.out.println("element: "+id+" expired");
            propertyCache.invalidate(id);

            Property property=propertyRepository.findPropertyById(id);
            propertyCache.putValue(id,new CacheEntry(property, 3000));

            return PropertyDto.transformProperty(property);
        }

        Property property=cacheEntry.property;
        return PropertyDto.transformProperty(property);
    }
}
