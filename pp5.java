
class Car {
 String owner;
String brandName;
  String serialNumber;
 double fuel;
 void startCar() {
        System.out.println("Car is starting...");
    }
    void stopCar() {
        System.out.println("Car is stopping...");
    }
    void checkFuel() {
        System.out.println("Current fuel: " + fuel + " liters");
    }

    void displayInfo() {
        System.out.println("Owner: " + owner);
        System.out.println("Brand: " + brandName);      System.out.println("Serial Number: " + serialNumber);
        System.out.println("Fuel: " + fuel + " liters");
    }
}

public class pp5 {

    public static void main(String[] args) {

        Car car1 = new Car();

        car1.owner = "Rahim";
        car1.brandName = "Toyota";
        car1.serialNumber = "TY12345";
        car1.fuel = 40.5;
        car1.displayInfo();
        System.out.println("----------------");
        car1.startCar();
        car1.checkFuel();
        car1.stopCar();
    }
}

