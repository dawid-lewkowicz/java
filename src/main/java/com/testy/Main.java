package com.testy;

import java.util.UUID;

interface Drivable {
    void drive();
}

interface Swimmable {
    void swim();
}

interface Flyable {
    void fly();
}

class Vehicle {
    
    protected UUID id;
    public Vehicle() {
        this.id = UUID.randomUUID();
    }

    public void start() {
        System.out.println("vehicle: " + id);
    };
}

class Car extends Vehicle implements Drivable{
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

class Moto extends Vehicle implements Drivable{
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

class Plane extends Vehicle implements Flyable{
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

class Boat extends Vehicle implements Swimmable{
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


public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        vehicle.start();

        Car car = new Car();
        car.start();
        car.drive();

        Moto moto = new Moto();
        moto.start();
        moto.drive();

        Plane plane = new Plane();
        plane.start();
        plane.fly();

        Boat boat = new Boat();
        boat.start();
        boat.swim();
    }
}