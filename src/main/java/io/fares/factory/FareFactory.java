package main.java.io.fares.factory;

import main.java.io.fares.Enum.FareEnum;
import main.java.io.fares.interfacess.Calc.AbstractCalc;
import main.java.io.fares.interfacess.Calc.BusCalc;
import main.java.io.fares.interfacess.Calc.TaxiCalc;
import main.java.io.fares.interfacess.Calc.TrainCalc;
import main.java.io.fares.message.exception.SystemException;

public class FareFactory {
    public static AbstractCalc createsOwnFareCalculationInstanse(FareEnum fareEnum){
        switch(fareEnum){
            case BUS:
                return new BusCalc();
            case TRAIN:
                return new TrainCalc();
            case TAXI:
                return new TaxiCalc();
            default:
                throw new SystemException("有効な交通手段の数値を入力してください。");
        }
    }
}
