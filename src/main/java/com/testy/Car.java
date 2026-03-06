package com.testy;

interface Drivable {
    void drive();
}

public class Car extends Vehicle implements Drivable{
    public Car(){
        super();
    }

    @Override
    public void start() {
        System.out.println("car: " + id);
    }

    @Override
    public void drive() {
        System.out.println("driving");
    }
}