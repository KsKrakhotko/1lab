package org.sitaris;

public class RegularTourist extends Tourist implements Bookable{
    private double personalBudget;
    private TourPackage favoriteTour;
    public RegularTourist(String surname, String name, int age, double personalBudget)
    {
        super(surname, name, age);
        this.personalBudget=personalBudget;
    }
    @Override
    public void bookTrip(TourPackage tourPackage) throws BookingException
    {
        if (tourPackage == null) {
            throw new BookingException("Турпакет не указан");
        }
        double totalCost = tourPackage.calculateCost();
        if (totalCost > personalBudget) {
            throw new BookingException("Недостаточно средств для бронирования тура: требуется " + totalCost);
        }
        Room room = tourPackage.getHotel().bookFirstAvailableRoom();
        tourPackage.book();
        personalBudget -= totalCost;
    }
    @Override
    public void book() throws BookingException
    {
    }
    @Override
    public double calculateCost()
    {
        return personalBudget;
    }
    public void setPersonalBudget(double personalBudget)
    {
        this.personalBudget=personalBudget;
    }
    public double getPersonalBudget() {
        return personalBudget;
    }

    public TourPackage getFavoriteTour() {
        return favoriteTour;
    }

    public void setFavoriteTour(TourPackage favoriteTour) {
        this.favoriteTour = favoriteTour;
    }
}
