package switche;

public class uloha1 {
    static void main(){
        System.out.println("==========================");
        System.out.println("        MENU        ");
        System.out.println("==========================");
        System.out.println("1 - Zakladny");
        System.out.println("2 - Zlavneny studentsky");
        System.out.println("3 - Cellodenny");
        System.out.println("==========================");
        System.out.print("Vyber si cislo listka:");

        java.util.Scanner scanner = new java.util.Scanner(System.in);

        int input = scanner.nextInt();

        switch(input){
            case 1:

                System.out.println("Zakladny");
                System.out.print("Vlož hotovosť (1.20): ");
                double cenaListkaZ = 1.20;
                double vlozenaHotovost = scanner.nextDouble();

                System.out.println("Vložil si: " + vlozenaHotovost);
                if (vlozenaHotovost >= cenaListkaZ){
                    double vydavok = vlozenaHotovost - cenaListkaZ;
                    System.out.println("Tvoj vydavok je: " + vydavok + " €.");
                    System.out.println("Prajem stastnu cestu");
                }else   System.out.println("Chyba: Nedostatok nezaplatených peňazí! Vraciam ti " + vlozenaHotovost + " €.");
                break;
            case 2:
                System.out.println("Zlavneny studentsky");
                System.out.print("Vlož hotovosť (0.60): ");
                double cenaListkaZl = 0.60;
                double vlozenaHotovost1 = scanner.nextDouble();

                System.out.println("Vložil si: " + vlozenaHotovost1);
                if (vlozenaHotovost1 >= cenaListkaZl){
                    double vydavok = vlozenaHotovost1 - cenaListkaZl;
                    System.out.println("Tvoj vydavok je: " + vydavok + " €.");
                    System.out.println("Prajem stastnu cestu");
                }else   System.out.println("Chyba: Nedostatok nezaplatených peňazí! Vraciam ti " + vlozenaHotovost1 + " €.");
                break;
            case 3:
                System.out.println("Celodenny");
                System.out.print("Vlož hotovosť (4.50): ");
                double cenaListkaC = 4.50;
                double vlozenaHotovost2 = scanner.nextDouble();

                System.out.println("Vložil si: " + vlozenaHotovost2);
                if (vlozenaHotovost2 >= cenaListkaC){
                    double vydavok = vlozenaHotovost2 - cenaListkaC;
                    System.out.println("Tvoj vydavok je: " + vydavok + " €.");
                    System.out.println("Prajem stastnu cestu");
                }else   System.out.println("Chyba: Nedostatok nezaplatených peňazí! Vraciam ti " + vlozenaHotovost2 + " €.");
                break;
            default:
                System.out.println("Nespravna volba");
        }

    }
}
