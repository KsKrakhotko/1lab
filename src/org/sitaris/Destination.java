package org.sitaris;

public class Destination {
    private String country;
    private String climate;
    public Destination(String country, String climate)
    {
        this.country=country;
        this.climate=climate;
    }
    public String getCountry() {
        return country;
    }
    public String getClimate() {
        return climate;
    }
}
