package vyrazy;

public class uloha2 {
    static void main(){
        int vek = 17;
        boolean maPozvanku = true;
        boolean jeVip = false;
        boolean jeNaCiernejListine = false;

        boolean mozeVstupit = (jeVip || (maPozvanku && vek >= 18 )) &&! jeNaCiernejListine;

        String sprava = mozeVstupit ? "BRANA SA OTVORILA" : "BRANA SA ZATVORILA";

        System.out.println(sprava);



    };
}
