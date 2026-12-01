import java.util.Scanner;

public class CasSesti {
    public static void main(String[] arg) {
        // Napraviti prazan niz brojeva od 7 elemenata,
        // ubaciti preko skenera vrednost za svaki element, i posle ga stampati.
        /*
        int[] nizBrojeva = new int[7];

        Scanner skener = new Scanner(System.in);

        for(int i = 0; i < nizBrojeva.length; i++) {
            System.out.println("Unesi element niza: ");
            nizBrojeva[i] = skener.nextInt();
        }

        // Stampanje
        System.out.println("Elementi niza su: ");
        for(int i = 0; i < nizBrojeva.length; i++) {
            System.out.println(nizBrojeva[i]);
        }

         */

        // Napraviti prazan niz Stringova od 7 elemenata.
        // Uneti vrednost za svaki preko Scanner-a i posle stampati sve koji su duzi od 7 (text.length>7).

        /*
        String[] tekst = new String[7];

        Scanner skener = new Scanner(System.in);

        for(int i = 0; i < tekst.length; i++) {
            System.out.println("Unesi neki tekst/rec: ");
            tekst[i] = skener.nextLine();
        }

        // Stampanje
        System.out.println("Reci koje imaju vise od 7 slova: ");
        for(int i = 0; i < tekst.length; i++) {
            if(tekst[i].length() > 7) {
                System.out.println(tekst[i]);
            }
        }

        // Napraviti proizvoljan niz brojeva. Izracunati sumu svih brojeva u nizu.

        int[] niz =  {34, 165, -91, 32, 23, 17};

        int suma = 0;

        for(int i = 0; i < niz.length; i++) {
            suma += niz[i];
        }
        System.out.println("Ukupan zbir je: " + suma);

         */

        // Napraviti proizvoljan niz String-ova, stampati sve koji pocinju sa 'A'.

        String[] nizStringova = {"Poruka", "Isporuka", "Avion", "auto", "Automat"};

        for(int i = 0; i < nizStringova.length; i++) {
            //String rec = nizStringova[i];
            //char pocetno = rec.charAt(0);

            if(nizStringova[i].charAt(0) == 'A') {
                System.out.println(nizStringova[i]);
            }
        }
    }
}
