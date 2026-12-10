package Backend;

import java.util.LinkedHashMap;
import java.util.Map;

public class Order {
    private final Map<Product, Integer> items;
    private boolean cancelled;
    private final String id;

    public Order(String id , Map<Product, Integer> cart) {
        this.id = id;
        this.items = new LinkedHashMap<>(cart);
    }//luu cac mon hang da duoc them vao gio hang
    public boolean isCancelled(){
        return cancelled;
    }
    public String getId() {
        return id;
    }
    public void cancel(){
        if(cancelled){
            throw new IllegalStateException("Don hang da duoc huy!");
        }
        for (var item : items.entrySet()){
            item.getKey().increaseStock(item.getValue());
            cancelled = true;
        }
    }
}