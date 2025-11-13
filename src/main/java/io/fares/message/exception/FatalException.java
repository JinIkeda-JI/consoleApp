package main.java.io.fares.message.exception;
/**
 * 今後ログイン処理などを行う際に致命的なエラーが発生する可能性を考え、例外クラスを定義。
 * 今回は使っていない。
*/
public class FatalException extends RuntimeException{
    public FatalException(String e){
        super(e);
    }
}
