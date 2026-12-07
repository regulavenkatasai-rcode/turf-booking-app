package com.turfbooking.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "turfs")
@Getter @Setter
public class Turf {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private int pricePerHour;

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getPricePerHour() { return pricePerHour; }
}