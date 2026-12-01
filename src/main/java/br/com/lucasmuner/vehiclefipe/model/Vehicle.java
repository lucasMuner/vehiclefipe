package br.com.lucasmuner.vehiclefipe.model;

public class Vehicle {
    private final String type;
    private final String model;
    private final String brand;
    private final String price;
    private final String year;

    public Vehicle(String type, String model, String brand, String price, String year) {
        this.type = type;
        this.model = model;
        this.brand = brand;
        this.price = price;
        this.year = year;
    }

    @Override
    public String toString() {
        return "type='" + type + '\'' +
                ", model='" + model + '\'' +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                ", year='" + year + '\'';
    }
}
