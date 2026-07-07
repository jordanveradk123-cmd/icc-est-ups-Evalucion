package controllers;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import model.LabSupply;

public class InventoryController {

  public Set<LabSupply>filterAndSortSupplies(List<LabSupply>supplies,int minimumStock){
    Set<LabSupply>filter = new TreeSet<>(
      (t1,t2)->{
        int compStock = Integer.compare(t1.getStock(),t2.getStock());
        if(compStock!=0){
        return compStock;
        }
        int compCodigo = t1.getCode().compareToIgnoreCase(t2.getCode());
        if(compCodigo==0){
          return 0;
        }
        int compCodigoV = t1.getCode().compareToIgnoreCase(t2.getCode());
        if(compCodigo!=0){
          return compCodigoV; 
        }
        return compCodigo;

      });
      for (LabSupply labSupply : supplies) {
        if(labSupply.getStock()>=minimumStock){
          filter.add(labSupply);
        }
        
      }
      return filter;
   
  }

  public  Map<String,Set<String>>groupCodesByStock(List<LabSupply>supplies){
     Map<String,Set<String>>groupCodes = new LinkedHashMap<>();

     groupCodes.put("HIGH", new LinkedHashSet<>());
     groupCodes.put("MEDIUM", new LinkedHashSet<>());
     groupCodes.put("LOW", new LinkedHashSet<>());

     for (LabSupply labSupply : supplies) {
      String com = labSupply.getCode().substring(6);
      if(labSupply.getStock()>=50){
        groupCodes.get("HIGH").add(com);
      }else if(labSupply.getStock()>=20 && labSupply.getStock()<50 ){
        groupCodes.get("MEDIUM").add(com);
      }else if (labSupply.getStock()<20){
        groupCodes.get("LOW").add(com);
      
     }

  }
  return groupCodes;
}

}
