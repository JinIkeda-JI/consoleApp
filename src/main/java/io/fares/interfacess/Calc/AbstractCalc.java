package main.java.io.fares.interfacess.Calc;

import main.java.io.fares.domain.FareDetail;

public abstract class AbstractCalc implements CalcInterface {
    public void confirmDistance(){
        System.out.println("移動距離[km]を入力してください。(小数第一位まで)");
    }

    public FareDetail calcAndStoreValues(double inputedDistance){
        int totalMoney = this.calc(inputedDistance);

        return this.storeValues(inputedDistance, totalMoney);
    }

    public void displayResistedMessage(FareDetail fareDetail){
        // FareDetail fareDetail = new FareDetail();
        // ArrayListの値を引数にいれてやるかここでとるかは検討
        System.out.println("=====明細登録完了=====");
        System.out.println("交通手段" + fareDetail.getFareEnum().getFare());
        System.out.println("移動距離" + fareDetail.getDistance() + "km");
        System.out.println("金額" + fareDetail.getFareMoney() + "円");
    }
}
