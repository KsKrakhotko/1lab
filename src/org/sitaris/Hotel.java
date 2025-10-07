package org.sitaris;

public class Hotel {
    protected int stars;
    protected String name;
    protected Room [] rooms;
    public Hotel(String name, int stars)
    {
        this.name=name;
        this.stars=stars;
        this.rooms = new Room[10];
        for(int i=0; i<10; i++)
        {
            rooms[i]=new Room(i+1);
        }
    }

    public String getName() {
        return name;
    }

    public int getStars() {
        return stars;
    }

    public Room[] getRooms() {
        return rooms;
    }

    public boolean hasAvailableRoom() {
        for (Room room : rooms) {
            if (!room.isBooked()) {
                return true;
            }
        }
        return false;
    }

    public Room bookFirstAvailableRoom() throws BookingException {
        for (Room room : rooms) {
            if (!room.isBooked()) {
                room.setBooked(true);
                return room;
            }
        }
        throw new BookingException("Нет доступных номеров в отеле " + name);
    }
}
//вносим изменения
