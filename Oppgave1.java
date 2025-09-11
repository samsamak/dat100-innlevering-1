import java.util.Scanner; // her importerer jeg scanner for å lese input fra brukeren

public class Oppgave1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);    // lager et scanner objekt for input 
        System.out.print("Skriv inn bruttoinntekt: ");  // ber bruker skrive inn inntekt
        double brutto = input.nextDouble();            // leser inntekten som et desimaltall
        
        double trinnskatt = 0;      // starter med 0 i trinnskatt
        
        // Beregner trinnskatt for hvert trinn
        if (brutto > 1410750) {              // trinn 5
            trinnskatt += (brutto - 1410750) * 0.177;      
            brutto = 1410750;
        }
        if (brutto > 942400){               // trinn 4
            trinnskatt += (brutto - 942400) * 0.167;
            brutto = 942400;
        }
        if (brutto > 697150){           // trinn 3
        trinnskatt += (brutto - 697150) * 0.137;
        brutto = 697150;
        }
        if(brutto > 306050){          // trinn 2
         trinnskatt += (brutto - 306050) * 0.04;
         brutto = 306050;
        }
        if (brutto > 217400){          // trinn 1
        trinnskatt += (brutto - 217400) * 0.017;
        brutto = 217400;
        }
            
        System.out.println("Trinnskatt å betale: " + trinnskatt + " kr");
    }
}