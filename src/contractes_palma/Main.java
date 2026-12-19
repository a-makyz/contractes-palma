package contractes_palma;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArrayList<Contracte> contractes = new ArrayList<>();
        File fitxer = new File("data/raw/2026_T3.csv");

        long inici = System.currentTimeMillis();
        try (Scanner lector = new Scanner(fitxer, "UTF-8")) {
            lector.nextLine(); // Salto la capçalera

            while (lector.hasNextLine()) {
                String linia = lector.nextLine();
                String[] camps = linia.split(";");

                if (camps.length < 4) {
                    System.out.println("--- Línia incompleta ignorada: " + linia + " ---");
                    continue;
                }
                String importText = camps[1].replace(".", "");
                importText = importText.replace(",", ".");
                double importNet = Double.parseDouble(importText.trim());
                // AQUÍ DINS (després del if i abans de tancar el while)
                // anirà la conversió de l'import i el new Contracte()
                Contracte c = new Contracte();
                c.data = camps[0];
                c.importEur = importNet;
                c.empresa = camps[2];
                c.objecte = camps[3];
                c.trimestreOrigen = "2026_T3";
                contractes.add(c);
            } // <-- Aquesta clau tanca el while

        } catch (FileNotFoundException e) {
            System.out.println("No s'ha trobat a: " + fitxer.getAbsolutePath());
        }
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
