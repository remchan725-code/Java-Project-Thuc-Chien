package Backend;

import java.util.LinkedHashMap;
import java.util.Map;

public class Order {
    private final Map<Product, Integer> items;
    private boolean cancelled;

    public Order(Map<Product, Integer> cart) {
        this.items = new LinkedHashMap<>(cart);
    }
    public boolean isCancelled(){
        return cancelled;
    }
    public void cancel(){
        if(cancelled){
            throw new IllegalStateException("Don hang da duoc huy!");
        }
        for (var item : items.entrySet()){
            item.getKey().increaseStock(item.getValue());
            cancelled = true;
        }
        cancelled = true;
    }
}