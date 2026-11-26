package polia;

public class polia {
    static void zobrazKinosalu(int[][] sedadla) {
        System.out.println("--- REZERVACNY SYSTEM KINOSALY ---");
        System.out.println("       --- PLATNO KINA ---");
        System.out.print("Sedadla: ");
        for (int j = 0; j < sedadla[0].length; j++) System.out.print((j + 1) + "   ");
        System.out.println();
        for (int i = 0; i < sedadla.length; i++) {
            System.out.print("Riadok " + (i + 1) + ": ");
            for (int j = 0; j < sedadla[i].length; j++) {
                System.out.print((sedadla[i][j] == 1 ? "[X]" : "[O]") + " ");
            }
            System.out.println();
        }
    }

    static int spocitajVolneSedadla(int[][] sedadla) {
        int volne = 0;
        for (int[] riadok : sedadla) {
            for (int sedadlo : riadok) {
                if (sedadlo == 0) volne++;
            }
        }
        return volne;
    }

    static boolean rezervujSedadlo(int[][] sedadla, int riadok, int stlpec) {
        if (riadok < 0 || riadok >= sedadla.length || stlpec < 0 || stlpec >= sedadla[0].length) return false;
        if (sedadla[riadok][stlpec] != 0) return false;
        sedadla[riadok][stlpec] = 1;
        return true;
    }

    public static void main(String[] args) {
        int[][] sedadla = {
                {1, 0, 1, 1, 0},
                {0, 0, 0, 1, 1},
                {1, 1, 1, 1, 1},
                {0, 1, 0, 0, 0}
        };

        zobrazKinosalu(sedadla);
        System.out.println("Volne sedadla: " + spocitajVolneSedadla(sedadla));

        java.util.Scanner s = new java.util.Scanner(System.in);
        System.out.print("Zadaj riadok (1-" + sedadla.length + "): ");
        int r = s.nextInt() - 1;
        System.out.print("Zadaj stlpec (1-" + sedadla[0].length + "): ");
        int c = s.nextInt() - 1;

        if (rezervujSedadlo(sedadla, r, c)) {
            System.out.println("Rezervovane.");
        } else {
            System.out.println("Nepodarilo sa rezervovat.");
        }

        zobrazKinosalu(sedadla);
        System.out.println("Volne sedadla: " + spocitajVolneSedadla(sedadla));
    }
}





