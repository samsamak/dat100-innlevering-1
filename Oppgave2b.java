import java.util.Scanner;
public class Oppgave2b {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        for(int i = 1; i <= 10; i++) {   // gjentar prosessen 10 ganger ved bruk av for løkke
            System.out.print("Skriv inn poengsum for student " + i + " (0-100): ");
            int poeng = input.nextInt();
            
            if (poeng < 0 || poeng > 100) {
                System.out.println("Feil: Ugyldig poengsum.");
            } else if (poeng >= 90) {
                System.out.println("Karakter: A");
            } else if (poeng >= 80) {
                System.out.println("Karakter: B");
            } else if (poeng >= 70) {
                System.out.println("Karakter: C");
            } else if (poeng >= 60) {
                System.out.println("Karakter: D");
            } else if (poeng >= 50) {
                System.out.println("Karakter: E");
            } else {
                System.out.println("Karakter: F");
            }
            System.out.println();
        }
        
        input.close();
    }
}
