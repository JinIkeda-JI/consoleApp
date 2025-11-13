package main.java.io.fares.util;

import main.java.io.fares.message.exception.SystemException;

public class Parse {
    public static int parseStringToInt(String str){
        try{
            return Integer.parseInt(str);
        } catch (NumberFormatException e){
            throw new SystemException("数値を入力してください。");
        }
    }

    public static double parseStringToDouble(String str){
        try{
            return Double.parseDouble(str);
        } catch (NumberFormatException e){
            throw new SystemException("数値を入力して下さい。");
        }
    }
}
