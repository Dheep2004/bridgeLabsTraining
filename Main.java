interface IGPS {
    void getCurrentLocation();
    void updateLocation();
}

abstract class Vehicle {
    private String vehicleId;
    private String driverName;
    private double ratePerKm;

    Vehicle(String vehicleId, String driverName, double ratePerKm) {
        this.vehicleId = vehicleId;
        this.driverName = driverName;
        this.ratePerKm = ratePerKm;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    public String getVehicleDetails() {
        return vehicleId + " " + driverName;
    }

    abstract double calculateFare(double distance);
}

class Car extends Vehicle implements IGPS {

    Car(String id, String name, double rate) {
        super(id, name, rate);
    }

    double calculateFare(double distance) {
        return distance * getRatePerKm();
    }

    public void getCurrentLocation() {
        System.out.println("Car Location");
    }

    public void updateLocation() {
        System.out.println("Car Updated");
    }
}

class Bike extends Vehicle implements IGPS {

    Bike(String id, String name, double rate) {
        super(id, name, rate);
    }

    double calculateFare(double distance) {
        return distance * getRatePerKm();
    }

    public void getCurrentLocation() {
        System.out.println("Bike Location");
    }

    public void updateLocation() {
        System.out.println("Bike Updated");
    }
}

class Auto extends Vehicle implements IGPS {

    Auto(String id, String name, double rate) {
        super(id, name, rate);
    }

    double calculateFare(double distance) {
        return distance * getRatePerKm();
    }

    public void getCurrentLocation() {
        System.out.println("Auto Location");
    }

    public void updateLocation() {
        System.out.println("Auto Updated");
    }
}

public class Main {
    public static void main(String[] args) {

        Vehicle v1 = new Car("C1", "Raj", 15);

        System.out.println(v1.getVehicleDetails());
        System.out.println(v1.calculateFare(10));
    }
}