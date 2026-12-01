import java.util.Scanner;

public class TreciCas {
    public static void main(String[] args) {

        /*
        int a = 5;
        int b = 3;

        int Sabiranje = a+b;
        int Oduzimanje = a-b;
        double Mnozenje = a*b;
        double Deljenje = a/b;

        char sabiranje = '+';
        char oduzimanje = '-';
        char mnozenje = '*';
        char deljenje = '/';

        switch(mnozenje) {
            case '+':
            System.out.println("Sabiranje " + Sabiranje);
            break;
            case '-':
                System.out.println("Oduzimanje " + Oduzimanje);
                break;
            case '*':
                System.out.println("Mnozenje: " + Mnozenje);
                break;
            case '/':
                System.out.println("Deljenje " + Deljenje);
                break;
        }
        */

        /*
        Scanner skener = new Scanner(System.in);

        System.out.println("Unesite vredost ocene od 1 do 5: ");
        int ocena = skener.nextInt();

        switch(ocena) {
            case 1:
                System.out.println("Nedovoljan");
                break;
            case 2:
                System.out.println("Dovoljan");
                break;
            case 3:
                System.out.println("Dobar");
                break;
            case 4:
                System.out.println("Vrlo dobar");
                break;
            case 5:
                System.out.println("Odlican");
                break;
            default:
                System.out.println("Neispravna ocena");
        }
        */

        /*
        Uneti preko konzole vrstu dozvole koju korisnik ima (A,B,C).
         Ispisati poruku o svakoj dozvoli(kakva je vrsta dozvole).
A -> Motor
B -> Auto
C -> Kamion
         */

        /*
        Scanner skener = new Scanner(System.in);

        System.out.println("Unesite koju vrstu dozovle imate (A, B ili C): ");
        String kategorija = skener.nextLine();


        switch(kategorija.toUpperCase()) {
            case "A":
                System.out.println("Motor");
                break;
            case "B":
                System.out.println("Auto");
                break;
            case "C":
                System.out.println("Kamion");
                break;
            default:
                System.out.println("Uneli ste pogresnu vrednost");
        }
        */

        Scanner skener = new Scanner(System.in);

        System.out.println("Unesite da li pripadate mladjoj (od 12 -18) ili starijoj grupi gradanja (iznad 18 godina):");
        String generacija = skener.nextLine();
        skener.nextLine();

        System.out.println("Unesite koliko imate godina: ");
        int brojGodina = skener.nextInt();

        switch(generacija) {
            case "mladji":
            if(brojGodina < 12) {
                System.out.println("Karta za bioskop kosta 300 dinara.");
            } else if(brojGodina >= 12 && brojGodina <= 15) {
                System.out.println("Karta za bioskop kosta 400 dinara.");
            } else if(brojGodina >= 16 && brojGodina <= 18) {
                System.out.println("Karta za bioskop kosta 500 dinara.");
            } else {
                System.out.println("Uneso si pogresnu starosnu grupu");
            }
            break;
            case "stariji":
                System.out.println("Karta za bioskop kosta 700 dinara.");
                break;
            default:
                System.out.println("Izaberite dve opcije mladji ili stariji i unesite broj godina:");
        }
    }
}
