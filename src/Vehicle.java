/** Abstract superclass for all vehicles. */
public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year){
        this.brand = (brand != null) ? brand : "Unknown";
        this.year=year;
    }
    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo(){
        System.out.println("Brand: " + brand + ", year: " + year);
    }
    public void setDriver(Driver driver){
        this.driver=driver;
    }

    boolean hasDriver(){
        return driver!=null;
    }

    public void displayDriver(){
        if(hasDriver()){
            driver.displayDriverInfo();
        }else{
            System.out.println("No driver assigned");
        }
    }
}
