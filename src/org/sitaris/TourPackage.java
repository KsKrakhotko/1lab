package org.sitaris;


public class TourPackage implements Bookable{
    private String name;
    private double price;
    private Transport transport;
    private Destination destination;
    private Hotel hotel;
    private boolean booked;
    public TourPackage(String name, Transport transport, Destination destination, Hotel hotel)
    {
        this.name=name;
        this.transport=transport;
        this.destination=destination;
        this.hotel=hotel;
        this.price = 0.0;
        this.booked = false;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public void setPrice(double price)
    {
        this.price=price;
    }
    public void setTransport(Transport transport)
    {
        this.transport=transport;
    }
    public void setDestination(Destination destination)
    {
        this.destination=destination;
    }
    public void setHotel(Hotel hotel)
    {
        this.hotel=hotel;
    }
    public String getName()
    {
        return name;
    }
    public double getPrice()
    {
        return price;
    }
    public Transport getTransport() {
        return transport;
    }
    public Destination getDestination() {
        return destination;
    }
    public Hotel getHotel() {
        return hotel;
    }

    @Override
    public double calculateCost() {
        return price + (transport != null ? transport.getCost() : 0.0);
    }
    @Override
    public void book() throws BookingException
    {
        if (booked) {
            throw new BookingException("Турпакет уже забронирован: " + name);
        }
        if (transport == null || destination == null || hotel == null) {
            throw new BookingException("Невозможно забронировать неполный турпакет");
        }
        if (!hotel.hasAvailableRoom()) {
            throw new BookingException("Нет свободных номеров для тура: " + name);
        }
        booked = true;
    }
}
