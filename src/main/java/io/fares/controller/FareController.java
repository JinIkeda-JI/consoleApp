package main.java.io.fares.controller;

import main.java.io.fares.Enum.MenuEnum;
import main.java.io.fares.factory.MenuFactory;
import main.java.io.fares.interfacess.Menu.MenuInterface;
import main.java.io.fares.service.FareService;
import main.java.io.fares.util.Parse;

public class FareController {
    public void showMenuList(){
        FareService.showMenuMessage();
    }

    public int getChosenMenuNumber(String selectedMenu){
        return Parse.parseStringToInt(selectedMenu);
    }

    public void callOwnProcess(int selectedMenuNumber){
        // メニューのインスタンスをもってくる
        MenuEnum menuEnum = MenuEnum.fromCode(selectedMenuNumber);
        MenuInterface useMenuInterface = MenuFactory.createSelectedMenuInstance(menuEnum);
        // メニュー内容を実行
        useMenuInterface.execute();
    }
}
