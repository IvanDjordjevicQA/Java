public class DrugiCas {

    public static void main (String[] args) {
        /*
        int a = 2; // 7, 1, 2 - vrednosti za testiranje redom
        int b = 2; // 5, 1, 2 - vrednosti za testiranje redom
        int zbir = a + b;
        int proizvod = a * b;

        // >, < ,==

        if (proizvod > zbir) {
            System.out.println("Sasvim izvesno!");
        } else if(proizvod == zbir) {
            System.out.println("Moze biti , ali ne mora da znaci!");
        } else {
            System.out.println("Skoro pa nemoguce!");
        }
        */

        //Napraviti promenljivu koja predstavlja ime korisnika koji se trazi
        // i promenljivu koja sadrzi ime nadjenog korisnika.
        //Istampati poruku ukoliko se ta dva imena poklapaju.

        String ime = "Ivan";
        String trazenoIme = "Goran";


       if(ime.equals(trazenoIme)) {
            System.out.println("Ispravan login podatak.");
        } else {
           System.out.println("Uneli ste pogresno login ime");
       }

       /*
       Napraviti dve promenljive koje sadrze neki broj godina.
        Stampati poruku ukoliko su obe vrednosti vece od 20.
        Stampati poruku ako je prva vrednost veca od 10 ili druga manja od 100.
        U suprotnom stampati neku default poruku
        */

        int brojGodina1 = 11;
        int brojGodina2 = 4007;

        if(brojGodina1 > 20 && brojGodina2 > 20) {
            System.out.println("Broj godina je veci od 20");
        } else if(brojGodina1 > 10 || brojGodina2 <100) {
            System.out.println("Uspesan print");
        } else {
            System.out.println("Promasili ste godine");
        }

        /*
        Napraviti promenljivu r koja predstavlja jednu stranicu kvadrata.
        Napraviti promenljivu koja sadrzi njenu povrsinu (r * r),
        takodje napraviti promenljivu koja sadrzi obim (4*r).
        Ukoliko su zbir i povrsina veci od 100,
        istampati poruku, ukoliko su zbir ili povrsina veci od 50, istampati poruku,
        u suprotnom istampati neku default poruku.
         */

        int r = 10;
        double povrsina = r * r;
        double obim = 4 * r;

        if(povrsina > 100 && obim >100) {
            System.out.println("Veci su od 100");
        } else if(povrsina > 50 || obim > 50) {
            System.out.println("Veci su od 50");
        } else {
            System.out.println("Male su vrednosti.");
        }

    }
}
