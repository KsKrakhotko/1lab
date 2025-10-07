package org.sitaris;

public class Transport {
    protected int speed;
    protected int capacity;
    protected double cost;
    public Transport(int capacity, int speed, double cost)
    {
        this.capacity=capacity;
        this.speed=speed;
        this.cost=cost;
    }
    public int getSpeed()
    {
        return speed;
    }
    public int getCapacity()
    {
        return capacity;
    }
    public double getCost()
    {
        return cost;
    }
    public void setSpeed(int speed)
    {
        this.speed=speed;
    }
    public void setCapacity(int capacity)
    {
        this.capacity=capacity;
    }
    public void setCost(double cost)
    {
        this.cost=cost;
    }

    public String getDescription() {
        return "Транспорт(вместимость=" + capacity + ", скорость=" + speed + ", стоимость=" + cost + ")";
    }
}
