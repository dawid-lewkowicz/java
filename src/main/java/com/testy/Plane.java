package com.testy;

interface Flyable {
    void fly();
}

public class Plane extends Vehicle implements Flyable{
    public Plane(){
        super();
    }

    @Override
    public void start() {
        System.out.println("plane: " + id);
    }
    
    @Override
    public void fly() {
        System.out.println("flying");
    }
}