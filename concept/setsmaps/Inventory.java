package concept.setsmaps;

import java.util.HashMap;
import java.util.Map;

public class Inventory { 
    private final Map<String, Integer> stock;

    public Inventory(){
        stock = new HashMap<>();
    }

    public void add(String item, int count){
        if(count <= 0){
            throw new IllegalArgumentException("Quantity must be positive");
        }
        stock.put(item, stock.getOrDefault(item, 0) + count);
    }

    public boolean remove(String item, int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity must be positive");
        }
        else if(stock.containsKey(item) && quantity <= stock.get(item)){
            int quant = stock.get(item);
            stock.put(item, (quant - quantity));
            if(quant == 0){
                stock.remove(item);
            }
            return true;
        }
        return false;
    }

    public int distinctItems(){
        return stock.size();
    }

    public int quantity(String item){
        return stock.getOrDefault(item, 0);
    }
}
