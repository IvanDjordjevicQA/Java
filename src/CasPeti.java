import java.util.Scanner;

public class CasPeti {
    public static void main(String[] arg) {

        // Istampati sve brojeve 0-100 i uz poruku da li su parni ili neparni

        /*
        int i = 0;

        while(i<=100) {
            if(i % 2 == 0) {
                System.out.println("Broj " + i + " je paran!");
            } else {
                System.out.println("Broj " + i + " je neparan.");
            }
            i++;
        }
        */

        // Unesite String sve dok se ne unese "!"
        /*
        Scanner skener = new Scanner(System.in);

        String tekst = " ";

        while(!(tekst.equals("!"))) {
            System.out.println("Unesi novi tekst: ");
            tekst = skener.nextLine();
            System.out.println(tekst);
        }



        // a) Unesite brojeve i racunaj njihovu sumu, cim suma predje 100, zaustaviti izvrsavanje.
        // Nakon izlaska iz while petlje vratiti ukupan broj brojeva koji je ukljucen u racunanju
        // te sume (koliko nam je brojeva trebalo da dodjemo do te sume)

        Scanner skenerBroj = new Scanner(System.in);

        int suma = 0;

        int kolikoBrojeva = 0;

        int kolikoBroja1 = 0;
        int kolikoBroja2 = 0;

        while(suma <= 100) {
            System.out.println("Unesite prvi broj: ");
            int broj1 = skenerBroj.nextInt();

            skenerBroj.nextLine();

            System.out.println("Unesite drugi broj: ");
            int broj2 = skenerBroj.nextInt();

            suma = broj1 + broj2;

            kolikoBroja1 += 1;
            kolikoBroja2 += 1;
            kolikoBrojeva = kolikoBroja1 + kolikoBroja2;

            if(suma > 100) {
                System.out.println("Suma je presla 100");
            }

        }
        System.out.println("Bilo nam je potrebno " + kolikoBrojeva + " brojeva, da predjemo 100.");

        */

        // Napraviti program korisnik unosi 4 broja i na kraju vraca njihov prosek.

        /*
        Scanner skener = new Scanner(System.in);

        int zbir = 0;
        int brojac = 0;

        while(brojac < 4) {
            System.out.println("Unesi broj: ");
            int broj = skener.nextInt();
            brojac++;
            zbir += broj;
        }
        double prosek = zbir / 4;
        System.out.println("Prosek brojeva je: " + prosek);
        */

        // Napraviti program koji broji koliko parnih brojeva ima 0-100.

        /*
        int i = 0;
        int brojac = 0;
        while(i <= 100) {
            if(i % 2 == 0) {
                brojac++;
            }
            i++;
        }
        System.out.println("Ulupno ima " + brojac + " parnih brojeva.");
        */

        // Korisnik unosi ceo pozitivan broj. Pomoću while petlje izbroj koliko cifara taj broj ima.

        Scanner skener = new Scanner(System.in);

        System.out.println("Unesi ceo visecifreni pozitivan broj: ");
        String broj = skener.nextLine();
        //System.out.println(broj.length());
        //
        // String brojCifra = " ";

       while(broj.equals(broj)) {
           broj.length();
           System.out.println("Ukupno ima " + broj.length());
           break;
       }
       /*
       int pozBroj = skener.nextInt();
       int brojac = 0;
       int i = 0;
       while(pozBroj) {
           pozBroj /
       }

        */
    }
}
