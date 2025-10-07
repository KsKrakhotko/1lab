package org.sitaris;

public class Plane extends Transport{
    private String airline;
    public Plane(int capacity, int speed, double cost, String airline)
    {
        super(capacity, speed, cost);
        this.airline=airline;
    }
    public String getAirline() {
        return airline;
    }
    public void setAirline(String airline)
    {
        this.airline=airline;
    }

    @Override
    public String getDescription() {
        return "Самолёт(" + airline + ") " + super.getDescription();
    }
}
