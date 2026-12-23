```mermaid
classDiagram
    class Main {
        +main(String[] args) void$
    }

    class Vehicle {
        <<abstract>>
        #String brand
        #int year
        -Driver driver
        #Vehicle(String brand, int year)
        +startEngine()* void
        +stopEngine()* void
        +displayInfo() void
        ~hasDriver() boolean
        +assignDriver(Driver driver) void
        +displayDriverInfo() void
    }

    class Car {
        -int doors
        -String fuelType
        +Car(String brand, int year, int doors, String fuelType)
        +startEngine() void
        +stopEngine() void
        +displayInfo() void
    }

    class Motorcycle {
        -boolean hasSidecar
        -String hasSideCarMessage
        +Motorcycle(String brand, int year, boolean hasSidecar)
        +startEngine() void
        +stopEngine() void
        +displayInfo() void
    }

    class Truck {
        -double capacity
        -int numAxles
        +Truck(String brand, int year, double capacity, int numAxles)
        +startEngine() void
        +stopEngine() void
        +displayInfo() void
    }

    class Driver {
        -String name
        -String licenseNumber
        +Driver(String name, String licenseNumber)
        +displayDriverInfo() void
        +getName() String
        +getLicenseNumber() String
    }

    Main "1" *-- "1" Vehicle : contains (nested)
    Main "1" *-- "1" Car : contains (nested)
    Main "1" *-- "1" Motorcycle : contains (nested)
    Main "1" *-- "1" Truck : contains (nested)
    Main "1" *-- "1" Driver : contains (nested)

    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck

    Vehicle "0..*" o-- "0..1" Driver : assigned driver
```
