import java.util.Scanner;

public class CetvrtiCas {
    public static void main(String[] arg) {

        // Petlje - praksa i intervju
        // Stampati sve neparne brojeve od 0 do 100 uz pomoc for petlje i if grane.

    /*
        for(int i = 0; i <= 100; i++) {
            if(i%2 != 0) {
                System.out.println(i + " je neparan broj");
            }
        }
        */

        /*
        Uneti preko terminala neki broj. Istampati sve parne brojeve do tog broja,
         ukoliko se nadje broj 27, zavrsiti izvrsavanje programa.
         */

        /*
        Scanner skener = new Scanner(System.in);

        System.out.println("Unesi neki celi broj, max vrednost 150: ");
        int broj = skener.nextInt();

        for(int i = 0; i <= broj; i++) {
            if(i%2 == 0) {
                System.out.println(i + " je paran broj");
            } else if(i == 27) {
                break;
            }
        }
    */
        /*
        Uneti preko terminala neki broj ponavljanja i neki string koji ce se ponoviti odredjen broj puta.
         */
       /*
        Scanner skener1 = new Scanner(System.in);

        System.out.println("Unesite broj ponavljanja: ");
        int brPonavljanja = skener1.nextInt();

        skener1.nextLine();

        System.out.println("Unesite neki tekst: ");
        String tekst = skener1.nextLine();

        for(int i=1; i <= brPonavljanja; i++) {
            System.out.println(i + ". " + tekst);
        }

        */

        // Izracunati sumu prvih 100 brojeva

        // int suma = 0;

        int suma = 0;
        for(int i = 0; i < 100; i++) {
            suma += i;
        }
        System.out.println("Suma je: " + suma);


        // Istampati brojeve od 100 do 0.
        for(int i = 100; i >= 0; i--) {
            System.out.println(i);
        }
    }
}
