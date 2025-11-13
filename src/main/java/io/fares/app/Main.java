package main.java.io.fares.app;

import java.util.Scanner;

import main.java.io.fares.controller.FareController;
import main.java.io.fares.controller.LoginController;
import main.java.io.fares.message.exception.FatalException;
import main.java.io.fares.message.exception.SystemException;
import main.java.io.fares.util.AppContent;

public class Main {

    public static void main(String[] args){
        
        // ログイン
        LoginController loginController = new LoginController();
        loginController.login();
        boolean isLogin = true;

        //コンソール入力受付の準備
        Scanner scanner = AppContent.getScanner();
        FareController fareController = new FareController();
        //isLoginがtrueの間は無限に繰り返す
        while(isLogin){
            //メニュー一覧を表示
            fareController.showMenuList();

            try{
                //メニューを選択させる
                String selectdMenu = scanner.next();
                int selectedMenuNumber = fareController.getChosenMenuNumber(selectdMenu);
        
                //それぞれの処理を呼び出す
                fareController.callOwnProcess(selectedMenuNumber);

            } catch(SystemException e){
                System.out.println("システムエラーが発生しました:" + e);
                continue;
            } catch(FatalException e){
                System.out.println("致命的なエラーが発生しました:" +  e);
                isLogin = false;
            } catch(Exception e){
                System.out.println("想定外のエラーが発生しました:" + e);
                isLogin = false;
            }
        }

        //ログアウト
        loginController.logout();
    }
}