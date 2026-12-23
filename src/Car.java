public class Car extends Vehicle{
    private final int doors;
    private final String fuelType;

    public Car(String brand,int year,int doors,String fuelType){
        super(brand, year);
        this.doors=doors;
        this.fuelType = (fuelType != null) ? fuelType : "Unknown";
    }
    @Override
    public void startEngine(){
        System.out.println(brand + " car: engine started.");
    }

    @Override
    public void stopEngine(){
        System.out.println(brand + " car: engine stopped.");
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Doors: " + doors + ", fuel: " + fuelType);
    }
}
