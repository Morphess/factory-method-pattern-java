package com.example.factory;

public class Client {

    public void run() {
        // fabric
        TransportFactory carFactory = new CarFactory();
        TransportFactory planeFactory = new PlaneFactory();

        // transport
        Transport car = carFactory.createTransport();
        Transport plane = planeFactory.createTransport();

        car.move();
        plane.move();
    }

    public static void main(String[] args) {
        new Client().run();
    }
}
