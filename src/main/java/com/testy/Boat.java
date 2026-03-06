package com.testy;

interface Swimmable {
    void swim();
}

public class Boat extends Vehicle implements Swimmable{
    public Boat(){
        super();
    }

    @Override
    public void start() {
        System.out.println("boat: " + id);
    }
    
    @Override
    public void swim() {
        System.out.println("swimming");
    }
}