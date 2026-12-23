public class ElectricCar extends Car{
    private final int batteryKwh;

    public ElectricCar(String brand,int year,int doors,int batteryKwh) {
        super(brand, year, doors, "Electric");
        this.batteryKwh=batteryKwh;
    }

    @Override
    public void startEngine(){
        System.out.println(brand+" electric car: motor powered on.");
    }
    @Override
    public void stopEngine(){
        System.out.println(brand + " electric car: motor powered off.");
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Battery: " + batteryKwh + " kWh");
    }
}
