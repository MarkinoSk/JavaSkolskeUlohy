package udajove_typy;

public class uloha2 {
    static void main() {
        int pocetListkov = 3;
        double cenaListka = 3.4;
        int pocetPukancov = 5;
        double cenaPukancov = 5.05;

        double medzisucetListkov = pocetListkov * cenaListka;
        double medzisucetPukancov = pocetPukancov * cenaPukancov;

        System.out.println("medzisucet za listkov:" + medzisucetListkov);
        System.out.println("medzisucet za pukance:" + medzisucetPukancov);
        System.out.println("Spolu:  " + (medzisucetPukancov + medzisucetListkov));
    }
}
