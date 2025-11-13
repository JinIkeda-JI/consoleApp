package main.java.io.fares.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FaresStore {
    private final static List<FareDetail> details = new ArrayList<>();

    public static void add(FareDetail fareDetail){
        details.add(fareDetail);
    }

    public static List<FareDetail> getAll(){
        return Collections.unmodifiableList(details);
    }

    public static int getTotalMoney(){
        int sum = 0;
        for (FareDetail d : details){
            sum += d.getFareMoney();
        }

        return sum;
    }
}
