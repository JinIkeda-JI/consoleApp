package main.java.io.fares.interfacess.Calc;

import main.java.io.fares.Enum.FareEnum;
import main.java.io.fares.domain.FareDetail;
import main.java.io.fares.domain.FaresStore;

public class TrainCalc extends AbstractCalc{
    //初乗り運賃150円
    private static final int INIT_MONEY = 150;

    //1.0キロごとに10円追加
    private static final int ADDITIONAL_MONEY = 10;
    private static final double DISTANCE_FOR_ADDITIONAL_MONEY = 1.0;

    @Override
    public int calc(double inputedDistance){
        int addtionalCount = (int) (inputedDistance / DISTANCE_FOR_ADDITIONAL_MONEY);
        return INIT_MONEY + ADDITIONAL_MONEY * addtionalCount;
    }

    @Override
    public FareDetail storeValues(double inputedDistance, int totalMoney){
        FareDetail detail = new FareDetail();
        detail.setFareEnum(FareEnum.TRAIN);
        detail.setDistance(inputedDistance);
        detail.setFareMoney(totalMoney);
        FaresStore.add(detail);
        return detail;
    }
}
