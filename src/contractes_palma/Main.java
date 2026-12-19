package contractes_palma;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        LectorCsv lector = new LectorCsv();
        ArrayList<Contracte> contractes = lector.llegirContractes("data/raw/2026_T3.csv", "2026_T3");
        
        long inici = System.currentTimeMillis();
        for (int i = 0; i < 5 && i < contractes.size(); i++) {
            contractes.get(i).mostraContracte();
        }
        long fi = System.currentTimeMillis();
        long tempsMs = fi - inici;
        double tempsSegons = tempsMs / 1000.0;
        System.out.println("Temps d'execució: " + tempsMs + " ms (" + tempsSegons + " s)");
        System.out.println("Total contractes carregats: " + contractes.size());
    }
}
