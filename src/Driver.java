public class Driver{
    private final String name;
    private final String licenseNumber;

    public Driver(String name, String licenseNumber){
        this.name=(name != null) ? name : "Unknown";
        this.licenseNumber=(licenseNumber != null) ? licenseNumber : "N/A";
    }

    public void displayDriverInfo(){
        System.out.println("Driver: " + name + ", license: " + licenseNumber);
    }
}
