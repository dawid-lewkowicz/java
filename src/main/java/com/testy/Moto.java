package com.testy;

interface Drivable {
    void drive();
}

public class Moto extends Vehicle implements Drivable{
    public Moto(){
        super();
    }

    @Override
    public void start() {
        System.out.println("moto: " + id);
    }

    @Override
    public void drive() {
        System.out.println("driving");
    }
}
