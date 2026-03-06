package com.testy;

import java.util.UUID;

public class Vehicle {
    
    protected UUID id;
    public Vehicle() {
        this.id = UUID.randomUUID();
    }

    public void start() {
        System.out.println("vehicle: " + id);
    };
}