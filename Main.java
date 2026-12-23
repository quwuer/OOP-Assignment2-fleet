public class Main {
  public static abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    protected Vehicle(String brand, int year){
      this.brand = brand;
      this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
      System.out.println("Vehicle brand: " + brand + ", year: " + year);
    }

    boolean hasDriver(){
      if(this.driver == null){
        return false;
      }else{
        return true;
      }
    }

    public void assignDriver(Driver driver){
      if(driver == null){
        System.out.println("Invalid assignment.");
        return;
      }

      if(hasDriver()){
        System.out.println("This vehicle already has Driver (" + this.driver.getLicenseNumber() + ")");
      }else{
        this.driver = driver;
        System.out.println("Driver " + driver.getName() + " assigned.");
      }
    }

    public void displayDriverInfo(){
      if(hasDriver()){
        System.out.println("Driver name: " + driver.getName() + ". License Plate: " + driver.getLicenseNumber());
      }else{
        System.out.println("This vehicle has no driver");
      }
    }
  }

  public static class Car extends Vehicle{
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType){
      super(brand, year);
      this.doors = doors;
      this.fuelType = fuelType;
      
    }

    @Override
    public void startEngine(){
      System.out.println(year + " " + brand + " car (" + fuelType + "): ignition started.");
    }

    @Override
    public void stopEngine(){
      System.out.println(year + " " + brand + " car: ignition stopped.");
    }

    @Override
    public void displayInfo(){
      super.displayInfo();
      System.out.println("Type: Car. Doors: " + doors + " doors. Fuel Type: " + fuelType);
    }
  }

  public static class Motorcycle extends Vehicle{
    private boolean hasSidecar;
    private String hasSideCarMessage;

    public Motorcycle(String brand, int year, boolean hasSidecar){
      super(brand, year);
      this.hasSidecar = hasSidecar;
      hasSideCarMessage = hasSidecar ? "Has side car" : "No side car";
    }

    @Override
    public void startEngine(){
      System.out.println(year + " " + brand + " motorcycle (" + hasSideCarMessage + "): ignition started.");
    }

    @Override 
    public void stopEngine(){
      System.out.println(year + " " + brand + " motorcycle: ignition stopped.");
    }

    @Override
    public void displayInfo(){
      super.displayInfo();
      System.out.println("Type: Motorcycle. Sidecar: " + hasSideCarMessage);
    }
  }

  public static class Truck extends Vehicle{
    private double capacity;
    private int numAxles;
    
    public Truck(String brand, int year, double capacity, int numAxles){
      super(brand, year);
      this.capacity = capacity;
      this.numAxles = numAxles;
    }

    @Override
    public void startEngine(){
      System.out.println(year + " " + brand + " truck ignition started.");
    }

    @Override 
    public void stopEngine(){
      System.out.println(year + " " + brand + " truck: ignition stopped.");
    }

    @Override
    public void displayInfo(){
      super.displayInfo();
      System.out.println("Type: Truck. Capacity: " + capacity + ". Axles: " + numAxles);
    }
  }

  public static class Driver{
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber){
      this.name = name;
      this.licenseNumber = licenseNumber;
    }

    public void displayDriverInfo(){
      System.out.println("Driver's name: " + name + ". License number: " + licenseNumber);
    }

    public String getName(){
      return name;
    }

    public String getLicenseNumber(){
      return licenseNumber;
    }
  }

  public static void main(String[] args){
    Car car1 = new Car("Toyota", 2020, 4, "Gazel");
    Motorcycle moto1 = new Motorcycle("Yamaha", 2022, false);
    Truck truck1 = new Truck("Volvo", 2024, 18.5, 3);

    Driver d1 = new Driver("Danel", "01kksdfk22");
    Driver d2 = new Driver("Didar", "02kksdfk22");

    Vehicle[] fleet = { car1, moto1, truck1 };

    car1.assignDriver(d1);
    moto1.assignDriver(d2);
    moto1.assignDriver(d1);

    for (Vehicle v : fleet){
      System.out.println("--------------------------------------------------------------");
      v.startEngine();
      v.displayInfo();
      v.stopEngine();
      v.displayDriverInfo();
    }
  }
}