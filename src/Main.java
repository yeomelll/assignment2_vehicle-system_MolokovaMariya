public class Main {
    public static void main(String[] args){
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("KamAZ", 2020, 15.0, 3);
        ElectricCar electricCar = new ElectricCar("Tesla", 2024, 4, 75);

        Driver aliya = new Driver("Aliya Sadykova", "KZ-100245");
        Driver daniyar = new Driver("Daniyar Omarov", "KZ-200731");

        car.setDriver(aliya);
        motorcycle.setDriver(aliya);
        truck.setDriver(daniyar);
        electricCar.setDriver(daniyar);

        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        for (Vehicle vehicle : vehicles){
            if (vehicle != null){
                vehicle.startEngine();
                vehicle.displayInfo();
                vehicle.stopEngine();
                vehicle.displayDriver();
                System.out.println("--------------------");
            }
        }
    }
}