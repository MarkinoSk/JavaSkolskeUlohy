
package metody;

import java.util.Scanner;

public class uloha1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        float zostatok = 100;
        int vstup;

        do {
            System.out.println("1. Zostatok");
            System.out.println("2. Vklad");
            System.out.println("3. Výber");
            System.out.println("4. Koniec");
            System.out.print("Vyber voľbu: ");

            vstup = sc.nextInt();

            switch (vstup) {
                case 1:
                    System.out.printf("Váš zostatok je %.2f €%n", zostatok);
                    break;

                case 2:
                    System.out.print("Vložte peniaze: ");
                    float vklad = sc.nextFloat();

                    zostatok = zostatok + vklad;

                    System.out.printf("Váš aktuálny stav je %.2f €%n", zostatok);
                    break;

                case 3:
                    System.out.println("Výber ešte nie je naprogramovaný.");
                    break;

                case 4:
                    System.out.println("Koniec programu.");
                    break;

                default:
                    System.out.println("Neplatná voľba.");
            }

        } while (vstup != 4);

        sc.close();
    }
}
