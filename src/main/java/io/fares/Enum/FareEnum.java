package main.java.io.fares.Enum;

import main.java.io.fares.message.exception.SystemException;

public enum FareEnum {
    //バス
    BUS(1,"バス"),
    //電車
    TRAIN(2,"電車"),
    //タクシー
    TAXI(3,"タクシー");

    private final int code;
    private final String fare;

    FareEnum(int code,String fare) {
        this.code = code;
        this.fare = fare;
    }

    public int getCode(){
        return code;
    }

    public String getFare(){
        return fare;
    }

    public static FareEnum fromCode(int code){
        for (FareEnum f : values()){
            if(f.code == code){
                return f;
            }    
        } 
        throw new SystemException("無効なコード" + code);
    }
}
