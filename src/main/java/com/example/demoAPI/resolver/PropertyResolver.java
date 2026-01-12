package com.example.demoAPI.resolver;

import com.example.demoAPI.dto.PropertyDto;
import com.example.demoAPI.service.JavaPropertyService;
import com.example.demoAPI.service.PropertyService;
import org.springframework.util.ObjectUtils;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class PropertyResolver {


    JavaPropertyService propertyService;

    public PropertyResolver(JavaPropertyService propertyService){
        this.propertyService=propertyService;
    }

    // THIS IS A REALLY BAD DESIGN DO NOT USE
//    public Map<String, Object> resolveProperty(Set<String> fields, int id){
//        HashMap<String, Object> response=new HashMap<>();
//        PropertyDto propertyDto=propertyService.getPropertyDto(id);
//
//        for (String field: fields){
//
//            String methodName="get"+Character.toUpperCase(field.charAt(0))+field.substring(1);
//
//            Object value= null;
//            try {
//                value = propertyDto.getClass().getMethod(methodName).invoke(propertyDto);
//            } catch (Exception e) {
//                System.out.println(e);
//            }
//
//            response.put(field, value);
//
//
//        }
//
//        return response;
//    }


    public PropertyDto resolveProperty(Set<String> fields, int id){
        PropertyDto propertyDto= propertyService.getPropertyDto(id);
        PropertyDto resolvedProperty= new PropertyDto();

        if(propertyDto!=null){
            resolvedProperty.setId(id);

            if(fields.contains("location")){
                resolvedProperty.setLocation(propertyDto.getLocation());
            }

            if(fields.contains("postedDate")){
                resolvedProperty.setPostedDate(propertyDto.getPostedDate());
            }
            if(fields.contains("squareFeet")){
                resolvedProperty.setSquareFeet(propertyDto.getSquareFeet());
            }
            if(fields.contains("age")){
                resolvedProperty.setAge(propertyDto.getAge());
            }



        }

        return resolvedProperty;
    }

    }
