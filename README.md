# Factory Method (Java)

Simple Java project demonstrating the Factory Method design pattern.

## Description
Creates different types of transport (Car, Plane) using factory classes instead of direct object instantiation.

## Structure
- `Transport` – interface
- `Car`, `Plane` – implementations
- `TransportFactory` – abstract factory
- `CarFactory`, `PlaneFactory` – concrete factories
- `Client` – demo class

## Run
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.example.factory.Client"
``` 
## Author
Morphes