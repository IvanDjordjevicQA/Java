public class CasSedni {
    public static void main(String[] arg) {

        // funkcije
        /*
        int a = 5;
        int y = 6;

        int rezultatSabiranja = sabiranje(5, 3);

        // stampajBrojeve();

         */

        // zadaci sa casa

        String[] text = {"Pogledaj", " dom", " svoj", " Andjele"};

       //System.out.println(stampajTeks(text));

        int[] celiBrojevi = {1, 17, 54, 34, 23, 90};

        //System.out.println(proizvodBrojeva(celiBrojevi));


        // treci
        int[] zaMaxBroj = {100000, 4990, 807, 3074, 6007};

        //System.out.println("Najveca vrednost je: " + maxBroj(zaMaxBroj));
        System.out.println(maximum(zaMaxBroj));

        // cetvrti
        String[] reciNaUvid = {"Anakaonda", "auto", "Jednina", " 2029", "A-345"};

        //stampajReci(reciNaUvid);


    }

    // pocetak funkcije

    // Sabiranje
    public static int sabiranje(int a, int y) {

        int rezultat = a + y;
        return rezultat;             // obavezan za vracanje vrednosti
    }

    public static String stampajTriTeksta(String prviTeks, String drugiTekst, String treciTekst) {
        String  tekstFinal = prviTeks + drugiTekst + treciTekst;
        return tekstFinal;
    }

    public static void stampajBrojeve() {
        for(int i = 0; i <= 100; i++) {
            System.out.println(i);
        }
    }

    // Zadaci sa casa

    // Napraviti metodu koja stampa niz String-ova


    // ovo nije dobro, pogledaj predavanja
    public static String stampajTeks(String[] niz) {
        String prica = " ";

        for(int i = 0; i < niz.length; i++) {
            prica = prica + niz[i];
        }
        return prica;
    }

    // Napraviti metodu koja racuna proizvod svih brojeva niza.

    public static int proizvodBrojeva(int[] niz) {
        int proizvod = 1;

        for(int i = 0; i < niz.length; i++) {
            proizvod *= niz[i];
        }

        return proizvod;
    }

    // Napraviti metodu koja za prosledjeni niz brojeva vraca najveci.
    // ovo ispod nije dobro
    public static int maxBroj(int[] niz) {
        int max = niz[0];

        for(int i = 0; i < niz.length; i++) {
            if(max > niz[i]) {
                return max;
            } else {
                max = niz[i];
                if(max > niz[i]) {
                    return max;
                }
            }
        }
        return max;
    }

    // dobro
    public static int maximum(int[] niz) {
        int max = niz[0];

        for(int i = 0; i < niz.length; i++) {
            if(niz[i] > max) {
                max = niz[i];
            }
        }
        return max;
    }

    // Napraviti metodu koja za prosledjeni niz Stringova stampa sve koji pocinju sa 'A'

    public static void stampajReci(String[] reci) {
        for(int i = 0; i < reci.length; i++) {
            if(reci[i].charAt(0) == 'A') {
              System.out.println("Rec " + reci[i] + " pocinje sa A");
            }
        }
    }

}
