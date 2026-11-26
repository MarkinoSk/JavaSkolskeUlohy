package vyrazy;

public class level_up {
    public static int celkovoHracov = 0;

//    ak by boli tieto premene v main tak su lokalne ale teraz su instancne
    public String meno;
    public int skore;

     static void main(){
         int staryPocet = celkovoHracov++;
         int novyPocet = ++celkovoHracov;

         System.out.println(staryPocet);
         System.out.println(novyPocet);
     };
}
