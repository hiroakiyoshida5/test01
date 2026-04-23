package main;

import service.Vehicle;
import service.Car;
import service.Bicycle;

public class Main {
    public static void main(String[] args){
        Vehicle v = new Vehicle();
        v.run();
        Car c = new Car();
        c.run();
        Bicycle b = new Bicycle();
        b.run();
    }
}
