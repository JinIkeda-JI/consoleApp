package main.java.io.fares.Enum;

import main.java.io.fares.message.exception.SystemException;

public enum MenuEnum {
    //明細登録
    RESIST_DETAIL(1),
    //明細照会
    SHOW_DETAIL(2),
    //合計金額表示
    SHOW_TOTAL(3),
    //ログアウト
    LOGOUT(9);

    private final int code;

    MenuEnum(int code) {
        this.code = code;
    }

    public int getCode(){
        return code;
    }

    public static MenuEnum fromCode(int code){
        for (MenuEnum f : values()){
            if(f.code == code){
                return f;
            }    
        } 
        
        throw new SystemException("無効なコード" + code);
    }

}
