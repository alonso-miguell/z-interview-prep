package com.example.demoAPI.service;

import com.example.demoAPI.dto.PropertyDto;
import com.example.demoAPI.entity.Property;
import com.example.demoAPI.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PropertyService {

    PropertyRepository propertyRepository;

    @Autowired
    public PropertyService(PropertyRepository propertyRepository){
        this.propertyRepository=propertyRepository;
    }

    public PropertyDto getProperty(int id){
        // try/ catch
        Property property=propertyRepository.findPropertyById(id);

        PropertyDto propertyDto=PropertyDto.transformProperty(property);

        //finally

        return propertyDto;
    }
}
