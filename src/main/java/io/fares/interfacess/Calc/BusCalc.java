package main.java.io.fares.interfacess.Calc;

import main.java.io.fares.Enum.FareEnum;
import main.java.io.fares.domain.FareDetail;
import main.java.io.fares.domain.FaresStore;

public class BusCalc extends AbstractCalc {

    private static final int INIT_MONEY = 180;

    @Override
    public int calc(double inputedDistance){
        // 初乗り運賃以降金額の加算をしないためinputedDistance使わんかった...
        return INIT_MONEY;
    }

    @Override
    public FareDetail storeValues(double inputedDistance, int totalMoney){
        FareDetail detail = new FareDetail();
        detail.setFareEnum(FareEnum.BUS);
        detail.setDistance(inputedDistance);
        detail.setFareMoney(totalMoney);
        FaresStore.add(detail);
        return detail;
    }
}
