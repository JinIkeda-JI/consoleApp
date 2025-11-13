package main.java.io.fares.interfacess.Calc;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import main.java.io.fares.Enum.FareEnum;
import main.java.io.fares.domain.FareDetail;
import main.java.io.fares.domain.FaresStore;
import main.java.io.fares.message.exception.SystemException;
import main.java.io.fares.util.AppContent;

public class TaxiCalc extends AbstractCalc{
    //夜間時間は22時～5時
    private static final LocalTime LATE_TIME_START = LocalTime.of(22,0);
    private static final LocalTime LATE_TIME_END = LocalTime.of(5,0);

    //夜間時間は金額1.2倍
    private static final double NIGHT_RATE = 1.2;
    private static final double NORMAL_RATE = 1.0;
    
    //初乗り運賃410円・1キロまで
    private static final int INIT_MONEY = 410;
    private static final double DISTANCE_FOR_INIT_MONEY = 1.0;

    //0.2キロごとに80円追加
    private static final int ADDITIONAL_MONEY = 80;
    private static final double DISTANCE_FOR_ADDITIONAL_MONEY = 0.2;
    
    @Override
    public int calc(double inputedDistance){
        double rate = isLateNight() ? NIGHT_RATE : NORMAL_RATE;
        double overDistance = inputedDistance > DISTANCE_FOR_INIT_MONEY ? inputedDistance - DISTANCE_FOR_INIT_MONEY : 0;
        int addtionalCount = (int) (overDistance / DISTANCE_FOR_ADDITIONAL_MONEY);
        return (int) ( rate * (INIT_MONEY + ADDITIONAL_MONEY * addtionalCount) );
    }

    @Override
    public FareDetail storeValues(double inputedDistance, int totalMoney){
        FareDetail detail = new FareDetail();
        detail.setFareEnum(FareEnum.TAXI);
        detail.setDistance(inputedDistance);
        detail.setFareMoney(totalMoney);
        FaresStore.add(detail);
        return detail;
    }


    public boolean isLateNight(){
        Scanner scanner = AppContent.getScanner();
        System.out.println("乗車した時間を入力してください。");
        String input = scanner.next();

        try{
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            LocalTime localtime = LocalTime.parse(input,formatter); 
            return localtime.isAfter(LATE_TIME_START) || localtime.isBefore(LATE_TIME_END);
        } catch(DateTimeParseException e){
            throw new SystemException("時刻は\"HH:mm\"方式で入力してください。");
        }
    }
}
