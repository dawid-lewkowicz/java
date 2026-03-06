package com.testy;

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