import java.util.Scanner; // her importerer jeg scanner for  lese input fra brukeren
public class Oppgave2a {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); //lager et scanner objekt for input
        System.out.print("Skriv inn poengsum:  "); // ber bruker skrive inn poengsum
        int poeng = input.nextInt();               // leser poeng som heltall
            
        if (poeng < 0 || poeng > 100) {    //utenfor omrdet 0-100 -> skriver ut feilmelding
            System.out.println("Feil:  Ugyldig poengsum.");
        } else if (poeng >= 90) {
            System.out.println("Karakter:  A");
        } else if (poeng >= 80) {
            System.out.println("Karakter:  B");
        } else if (poeng >= 70) {
            System.out.println("Karakter:  C");
        } else if (poeng >= 60) {
            System.out.println("Karakter:  D");
        } else if (poeng >= 50) {
            System.out.println("Karakter:  E");
        } else {
            System.out.println("Karakter:  F");
        }
        
        input.close();    
    }  
}