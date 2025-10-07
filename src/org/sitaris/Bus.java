package org.sitaris;

public class Bus extends Transport{
    private String brand;
    private int number;
    public Bus(int capacity, int speed, double cost, String brand, int number)
    {
        super(capacity, speed, cost);
        this.brand=brand;
        this.number=number;
    }

    public String getBrand() {
        return brand;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String getDescription() {
        return "Автобус(" + brand + "-" + number + ") " + super.getDescription();
    }
}
