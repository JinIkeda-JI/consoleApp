package main.java.io.fares.interfacess.Menu;

import main.java.io.fares.domain.FaresStore;

public class ShowTotalMenu implements MenuInterface{
    public void execute(){
        System.out.println("-----合計金額-----");
        System.out.println(FaresStore.getTotalMoney() + "円");
    }
}
