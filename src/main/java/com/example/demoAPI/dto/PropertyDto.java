package com.example.demoAPI.dto;

import com.example.demoAPI.entity.Property;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PropertyDto {

    int id;
    String location;
    //    User user;
    String postedDate;
    double squareFeet;
    String age;

    public static PropertyDto transformProperty(Property property) {
        return PropertyDto.builder()
                .id(property.getId())
                .location(property.getLocation())
                .postedDate(property.getPostedDate().toString())
                .squareFeet(property.getSquareFeet())
                .age(Integer.toString(property.getAge()))
                .build();
    }
}
