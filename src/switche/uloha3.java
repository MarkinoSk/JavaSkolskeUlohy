import java.util.Scanner;

public class uloha3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tajneCislo = 42;
        int pocetPokusov = 0;
        int tip = 0;

        while (tip != tajneCislo) {
            System.out.print("Zadaj tip: ");
            tip = sc.nextInt();
            pocetPokusov++;

            if (tip < tajneCislo) {
                System.out.println("Moje číslo je väčšie!");
            } else if (tip > tajneCislo) {
                System.out.println("Moje číslo je menšie!");
            }
        }

        System.out.println("Gratulujem! Uhádol si číslo "
                + tajneCislo + " na " + pocetPokusov + ". pokus.");
        sc.close();
    }
}