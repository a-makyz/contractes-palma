package contractes_palma;
public class Main {

    public static void main(String[] args) {
        Contracte contracte;
        contracte = new Contracte();
        
        contracte.data = "01/07/2026";
        contracte.importEur = 363.00;
        contracte.empresa = "GABRIELA  SEGUI AGUILO";
        contracte.objecte = "REDACCIÓ D'UN TEXT PER EXPOSICIÓ DE MARIA LUISA AGUILÓ A L'ESPAI COR";
        contracte.trimestreOrigen = "2026_T3";
        
        contracte.mostraContracte();                
    }
    
}
