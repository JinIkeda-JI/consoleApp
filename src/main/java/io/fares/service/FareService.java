package main.java.io.fares.service;

public class FareService {
    public static void showMenuMessage(){
        System.out.println("-----メニュー一覧-----");
        System.out.println("1. 明細登録");
        System.out.println("2. 明細照会");
        System.out.println("3. 合計金額表示");
        System.out.println("9. ログアウト");
        System.out.println("---------------------");
    }

    public static void showFareOptions(){
        System.out.println("-----交通手段一覧-----");
        System.out.println("1. バス");
        System.out.println("2. 電車");
        System.out.println("3. タクシー");
        System.out.println("---------------------");
    }
}
