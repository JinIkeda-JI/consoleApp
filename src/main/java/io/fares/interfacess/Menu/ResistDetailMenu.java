package main.java.io.fares.interfacess.Menu;

import java.util.Scanner;

import main.java.io.fares.Enum.FareEnum;
import main.java.io.fares.domain.FareDetail;
import main.java.io.fares.factory.FareFactory;
import main.java.io.fares.interfacess.Calc.AbstractCalc;
import main.java.io.fares.message.exception.SystemException;
import main.java.io.fares.service.FareService;
import main.java.io.fares.util.AppContent;
import main.java.io.fares.util.Parse;

public class ResistDetailMenu implements MenuInterface {
    //distanceValueCheckにて小数第一位までを許容するように一時的に10をかける
    private final int toInt = 10;

    public void execute() {

        Scanner scanner = AppContent.getScanner();

        FareService.showFareOptions();

        //交通手段のインスタンスを生成
        int selectedFare = Parse.parseStringToInt(scanner.next());
        FareEnum fareEnum = FareEnum.fromCode(selectedFare);
        AbstractCalc fareCalcInstance = FareFactory.createsOwnFareCalculationInstanse(fareEnum);

        //移動距離を確認
        fareCalcInstance.confirmDistance();
        double inputedDistance = distanceValueCheck(Parse.parseStringToDouble(scanner.next()));

        //金額を計算したうえで格納し、コンソールに出力する
        FareDetail detail = fareCalcInstance.calcAndStoreValues(inputedDistance);
        fareCalcInstance.displayResistedMessage(detail);
    }

    private double distanceValueCheck(double distance) {
        if(distance < 0){
            throw new SystemException("距離は正の値を入力してください");
        } 
        
        int scaledDistance = (int) (distance * toInt);
        if(scaledDistance != distance * toInt){
            throw new SystemException("距離は小数第一位まで入力するようにしてください。");
        }

        return distance;
    }
}
