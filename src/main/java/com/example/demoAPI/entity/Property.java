package com.example.demoAPI.entity;

import lombok.Builder;
import lombok.Data;

import java.util.Date;

//@Entity
@Builder
@Data
public class Property {
    /**
     * id
     * location
     * price
     * user
     * date posted
     * squarefeet
     * age
     *
     */

    int id;
    String location;
//    User user;
    Date postedDate;
    double squareFeet;
    int age;

}
