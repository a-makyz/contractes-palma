package contractes_palma;
public class Contracte {
    
    //Definim les dades que llegirà el programa
    public String data;
    public double importEur;
    public String empresa;
    public String objecte;
    public String trimestreOrigen;
    
    //Fem un mètode per mostrar la info dels contractes
    public void mostraContracte(){
        System.out.println("Data: " + data);
        System.out.println("Import: " + importEur + " €");
        System.out.println("Empresa: " + empresa);
        System.out.println("Concepte: " + objecte);
        System.out.println("Trimestre: " + trimestreOrigen);
        System.out.println("---------------------------------------------------");               
    }   
}

    