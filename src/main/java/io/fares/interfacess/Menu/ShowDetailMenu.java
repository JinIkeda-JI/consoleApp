package main.java.io.fares.interfacess.Menu;

import java.util.List;

import main.java.io.fares.domain.FareDetail;
import main.java.io.fares.domain.FaresStore;

public class ShowDetailMenu implements MenuInterface {
    public void execute() {
        List<FareDetail> allFares = FaresStore.getAll();

        for (FareDetail detail : allFares) {
            System.out.println("------------------------------------");
            System.out.println("交通手段" + detail.getFareEnum().getFare());
            System.out.println("移動距離" + detail.getDistance() + "km");
            System.out.println("金額" + detail.getFareMoney() + "円");
            System.out.println();
        }
    }
}
