abstract class Vehicle {
    String brand, model;
    double price;

    Vehicle(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    abstract void displayDetails();
}

class Car extends Vehicle {
    int seats;

    Car(String brand, String model, double price, int seats) {
        super(brand, model, price);
        this.seats = seats;
    }

    @Override
    void displayDetails() {
        System.out.println("Vehicle Type: Car");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: Rs." + price);
        System.out.println("Seats: " + seats);
    }
}

class Bike extends Vehicle {
    String bikeType;

    Bike(String brand, String model, double price, String bikeType) {
        super(brand, model, price);
        this.bikeType = bikeType;
    }

    @Override
    void displayDetails() {
        System.out.println("Vehicle Type: Bike");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: Rs." + price);
        System.out.println("Bike Type: " + bikeType);
    }
}

public class VehicleShowroom {
    public static void main(String[] args) {
        Car car = new Car("Hyundai", "i20", 850000, 5);
        Bike bike = new Bike("Honda", "Shine", 90000, "Commuter");

        // Upcasting
        Vehicle v1 = car;
        Vehicle v2 = bike;

        System.out.println("VEHICLE SHOWROOM DETAILS");
        v1.displayDetails();

        System.out.println();
        v2.displayDetails();
    }
}
