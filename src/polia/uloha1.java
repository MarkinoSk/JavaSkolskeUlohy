
        //meteorologicka stanica zaznamenava denne uhrny zrazok v milimetroch pocas jedneho tydna do jednorozmerneho pola realnych  cisel(float) Vytvor program ktory

        // 1 vytvor pole realnych cisel float xraxky = {12.5,0.0,45.2,0.0,8.1,31.0,0.0}
        // 2. napis staticku metodu stanic float vypocitajCelkoveZrazky(float[] zrazky) ktora pomocou cyklu for-each spocita celkovy uhrn zrazok
        // 3. napis staticku metodu static int spocitajDniSDazdom(float[] zrazky) ktora zisti pocet dni a s kladnym uhrnom zrazok (>0.0)
        // 4. napis staticku metodu static int najdiNajdazdivejsiDen(float[] zrazky) ktora vrati index dna s najvyssim uhrnom zrazok
        // 5. v hlavnej metode main vypis kompletny rozpis zrazok po dnoch celkovy uhrn priemerne denne zrazky a najdazdivejsie dni

package polia;

        public class uloha1 {

            public static float vypocitajCelkoveZrazky(float[] zrazky) {
                float suma = 0.0f;
                for (float z : zrazky) {
                    suma += z;
                }
                return suma;
            }

            public static int spocitajDniSDazdom(float[] zrazky) {
                int pocet = 0;
                for (float z : zrazky) {
                    if (z > 0.0f) {
                        pocet++;
                    }
                }
                return pocet;
            }

            public static int najdiNajdazdivejsiDen(float[] zrazky) {
                if (zrazky.length == 0) return -1;
                int maxIndex = 0;
                for (int i = 1; i < zrazky.length; i++) {
                    if (zrazky[i] > zrazky[maxIndex]) {
                        maxIndex = i;
                    }
                }
                return maxIndex;
            }

            public static void main(String[] args) {
                float[] zrazky = {12.5f, 0.0f, 45.2f, 0.0f, 8.1f, 31.0f, 0.0f};

                System.out.println("Rozpis zrazok po dnoch:");
                for (int i = 0; i < zrazky.length; i++) {
                    System.out.println("Den " + (i + 1) + ": " + zrazky[i] + " mm");
                }

                float celkovyUhrn = vypocitajCelkoveZrazky(zrazky);
                float priemer = celkovyUhrn / zrazky.length;
                int dniSDazdom = spocitajDniSDazdom(zrazky);
                int najDen = najdiNajdazdivejsiDen(zrazky);

                System.out.println("\nCelkovy uhrn zrazok: " + celkovyUhrn + " mm");
                System.out.println("Priemerne denne zrazky: " + priemer + " mm");
                System.out.println("Pocet dni s dazdom: " + dniSDazdom);
                System.out.println("Najdazdivejsi den: Den " + (najDen + 1) + " s uhrnom " + zrazky[najDen] + " mm");
            }
        }
