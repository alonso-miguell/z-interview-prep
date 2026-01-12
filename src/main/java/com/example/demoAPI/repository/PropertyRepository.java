package com.example.demoAPI.repository;

import com.example.demoAPI.entity.Property;

public interface PropertyRepository
//implement ORM
    //JPA
    //HIbernate
{

    public Property findPropertyById(int id);
}
