package com.example.demoAPI.controller;

import com.example.demoAPI.dto.PropertyDto;
import com.example.demoAPI.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("/v1/property")
public class PropertyController {
// GET /version/entity/{id}
//POST    /v1/property
    //PUT/ DELETE /v1/version/entity/{id}


    PropertyService propertyService;

    @Autowired
    PropertyController(PropertyService propertyService){
        this.propertyService=propertyService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<PropertyDto> getProperties(@PathVariable Integer id){
        PropertyDto propertyDto=propertyService.getProperty(id);

        return ResponseEntity.ok( propertyDto);
    }

}
