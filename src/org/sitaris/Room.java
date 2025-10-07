package org.sitaris;

public class Room {
    private int number;
    private double cost;
    private boolean booked;
    public Room(int number)
    {
        this.number=number;
        this.cost = 0.0;
        this.booked = false;
    }
    public void setNumber(int number)
    {
        this.number=number;
    }
    public int getNumber()
    {
        return number;
    }
    public void setCost(double cost)
    {
        this.cost=cost;
    }
    public double getCost() {
        return cost;
    }
    public boolean isBooked() {
        return booked;
    }
    public void setBooked(boolean booked) {
        this.booked = booked;
    }
}
