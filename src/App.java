import java.security.KeyStore.Entry;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import controllers.InventoryController;
import model.LabSupply;

public class App {
    public static void main(String[] args) throws Exception {
        List<LabSupply>supplies = new ArrayList<>();

        supplies.add(new LabSupply("IN-205-104","Ana Torres",80));
        supplies.add(new LabSupply("IN-201-101","Luis Mora",15));
        supplies.add(new LabSupply("IN-208-108","Carlos Vega",45));
        supplies.add(new LabSupply("IN-205-104","Ana Torres",80));
        supplies.add(new LabSupply("IN-203-103","Luis Andrade",30));
        supplies.add(new LabSupply("IN-207-107","Mateo Rojas",8));
        supplies.add(new LabSupply("IN-202-102","Sofia Cordero",55));
        supplies.add(new LabSupply("IN-206-106","Carlos Mendez ",90));
        supplies.add(new LabSupply("IN-204-105","Ana Molina",20));

        InventoryController controlador = new InventoryController();
        System.out.println("Metodo A");
        Set<LabSupply>filter=controlador.filterAndSortSupplies(supplies,8 );
        for (LabSupply labSupply : filter) {
            System.out.println("-"+labSupply.getCode()+"("+labSupply.getManager()+")");
            
        }

        System.out.println("Metodo B");
         Map<String,Set<String>>groupCodes=controlador.groupCodesByStock(supplies);
         for (Map.Entry<String,Set<String>>entry: groupCodes.entrySet()) {
            System.out.println("-"+entry.getKey()+entry.getValue());
            
         }
      
    }
}
