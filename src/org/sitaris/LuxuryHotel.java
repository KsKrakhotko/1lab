package org.sitaris;

public class LuxuryHotel extends Hotel{
    private boolean hasSpa;
    private boolean hasPool;
    public LuxuryHotel(String name, int stars, boolean hasSpa, boolean hasPool)
    {
        super(name, stars);
        this.hasSpa=hasSpa;
        this.hasPool=hasPool;
    }
    public void setHasSpa(boolean hasSpa)
    {
        this.hasSpa=hasSpa;
    }
    public void setHasPool(boolean hasPool)
    {
        this.hasPool=hasPool;
    }
    public boolean getHasSpa()
    {
        return hasSpa;
    }
    public boolean getHasPool(){
        return hasPool;
    }
}
