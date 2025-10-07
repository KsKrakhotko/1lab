package org.sitaris;

public abstract class Tourist {
    protected String name;
    protected String surname;
    protected int age;
    public abstract void bookTrip(TourPackage tourPackage) throws BookingException;
    public Tourist(String surname, String name, int age)
    {
        this.surname=surname;
        this.name=name;
        this.age=age;
    }
    public void setAge(int age)
    {
        if(age<0)
        {
            throw new IllegalArgumentException("Возраст не может быть отрицательным");
        }
        this.age=age;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public void setSurname(String surname)
    {
        this.surname=surname;
    }
    public String getSurname()
    {
        return surname;
    }
    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }
}
