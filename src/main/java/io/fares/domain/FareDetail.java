package main.java.io.fares.domain;

import main.java.io.fares.Enum.FareEnum;

public class FareDetail {
    private FareEnum fareEnum;
    private double distance;
    private int fareMoney;

    public void setFareEnum(FareEnum fareEnum){
        this.fareEnum = fareEnum;
    }

    public void setDistance(double distance){
        this.distance = distance;
    }

    public void setFareMoney(int fareMoney){
        this.fareMoney = fareMoney;
    }

    public FareEnum getFareEnum(){
        return fareEnum;
    }

    public double getDistance(){
        return distance;
    }

    public int getFareMoney(){
        return fareMoney;
    }
}
