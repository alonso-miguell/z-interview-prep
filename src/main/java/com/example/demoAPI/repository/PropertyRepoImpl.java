package com.example.demoAPI.repository;

import com.example.demoAPI.entity.Property;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.HashMap;

@Repository
public class PropertyRepoImpl implements PropertyRepository {


    @Override
    public Property findPropertyById(int id) {
        Property property1=Property.builder()
                .age(20)
                .id(1)
                .location("NY")
                .postedDate(new Date())
                .squareFeet(200)
                .build();
        Property property2=Property.builder()
                .age(10)
                .id(2)
                .location("California")
                .postedDate(new Date())
                .squareFeet(100)
                .build();
        Property property3=Property.builder()
                .age(5)
                .id(3)
                .location("NY")
                .postedDate(new Date())
                .squareFeet(300)
                .build();

        HashMap<Integer, Property> propertyHashMap=new HashMap<>();
        propertyHashMap.put(1,property1);
        propertyHashMap.put(2,property2);
        propertyHashMap.put(3,property3);


        System.out.println("Reading from repo");
        return propertyHashMap.getOrDefault(id, null);
    }
}
