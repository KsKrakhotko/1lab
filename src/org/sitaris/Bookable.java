package org.sitaris;

public interface Bookable {
    void book() throws BookingException;
    double calculateCost();
}
