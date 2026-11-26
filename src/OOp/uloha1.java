package OOp;

class VesmirnaSonda {
    String nazov;
    String cielovaPlaneta;
    int rokVypustenia;
    float rychlostKmS;
    boolean jeAktivna;

    void zobrazStav() {
        System.out.println(
                "=== Vesmirna SONDA: INICIALIZACIA REFERENCIOU ===" + "\n" +
                "Sonda: " + nazov +
                " | Ciel: " + cielovaPlaneta +
                " | Rok: " + rokVypustenia +
                " | Rychlost: " + rychlostKmS + " km/s" +
                " | Aktivna: " + jeAktivna);
    }
}

public class uloha1 {
    public static void main(String[] args) {
        VesmirnaSonda sonda1 = new VesmirnaSonda();
        sonda1.nazov = "Voyager 1";
        sonda1.cielovaPlaneta = "Jupiter / medzihviezdnypriestor";
        sonda1.rokVypustenia = 1977;
        sonda1.rychlostKmS = 17.0f;
        sonda1.jeAktivna = true;

        sonda1.zobrazStav();

        VesmirnaSonda sonda2 = sonda1;
        sonda2.rychlostKmS = 17.2f;

        sonda1.zobrazStav();
        sonda2.zobrazStav();

        VesmirnaSonda sonda3 = new VesmirnaSonda();
        sonda3.nazov = "New Horizons";
        sonda3.cielovaPlaneta = "Pluto";
        sonda3.rokVypustenia = 2006;
        sonda3.rychlostKmS = 16.26f;
        sonda3.jeAktivna = true;

        sonda3.zobrazStav();
    }
}