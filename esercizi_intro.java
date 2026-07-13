import java.util.Scanner;

public class esercizi_intro {

    public static void main(String[] args) {

        //esercizio_1();
        //esercizio_2();
        //esercizio_3();
        //esercizio_4();
        esercizio_5();
  
    }


    public static void esercizio_1() {

        int num = 2;

        if (num % 2 == 0) {
            System.out.println("Il numero " + num + " è pari");
        } else {
            System.out.println("Il numero " + num + " è dispari");
        }
    }


    public static void esercizio_2() {

        int[] numeri = {10, 6, 30, 3, 8,15};

        int sommaTotale = 0;
        int contatoreTotale = 0;

        int sommaPari = 0;
        int contatorePari = 0;

        int sommaDispari = 0;
        int contatoreDispari = 0;


        for (int numero : numeri) {

            sommaTotale += numero;
            contatoreTotale++;

            if (numero % 2 == 0) {

                sommaPari += numero;
                contatorePari++;

            } else {

                sommaDispari += numero;
                contatoreDispari++;
            }
        }


        double mediaTotale = (double) sommaTotale / contatoreTotale;
        double mediaPari = (double) sommaPari / contatorePari;
        double mediaDispari = (double) sommaDispari / contatoreDispari;


        System.out.println("Media totale: " + mediaTotale);
        System.out.println("Media pari: " + mediaPari);
        System.out.println("Media dispari: " + mediaDispari);
  
    }

    public static void esercizio_3() {

        int[] numeri = {10, 6, 30, 3, 8,15};
        for (int i = 0; i < numeri.length; i++) {

            if (i % 2 == 0) {

                System.out.println(numeri[i]);

            }

        }
 
    }

    public static void esercizio_4() {

        int[] numeri = {10, 6, 30, 3, 8,15};
        int nMax = numeri[0];

        for (int i = 1; i < numeri.length; i++) {

            if (numeri[i] > nMax) {
                nMax = numeri[i];
            }
        }

        System.out.println("Il numero massimo e': " + nMax);
 
    }

    public static void esercizio_5() {

        Scanner input = new Scanner(System.in); /*Ho importato la classe scanner per leggere dati inseriti dall'utente  */

        
        System.out.print("Quanti numeri vuoi inserire? ");

        int lunghezza = input.nextInt(); //input.nextInt() permette di legge un numero intero

        int[] numeri = new int[lunghezza];

        for (int i = 0; i < numeri.length; i++) {

            System.out.print("Inserisci il numero " + (i + 1) + ": ");

            numeri[i] = input.nextInt();

        }

        int somma = 0;

        for (int i = 0; i < numeri.length; i++) {

            somma += numeri[i];

        }

        System.out.println("La sommatoria dei numeri è: " + somma);

        input.close();
    }

}


   