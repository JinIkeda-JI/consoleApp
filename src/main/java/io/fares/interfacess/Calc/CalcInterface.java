package main.java.io.fares.interfacess.Calc;

import main.java.io.fares.domain.FareDetail;

public interface CalcInterface {
    public abstract int calc(double inputedDistance);

    public abstract FareDetail storeValues(double inputedDistance, int totalMoney);
}
