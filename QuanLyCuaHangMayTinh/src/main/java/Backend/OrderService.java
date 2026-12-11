package Backend;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;

public class OrderService {
    private final Map<String, Order> orders = new LinkedHashMap<>();
    private int nextOrderNumber = 1;
    public Order placeOrder(Map<Product, Integer> cart) {
        
        if (cart.isEmpty()) {
            throw new IllegalArgumentException("Gio hang trong!");
        }
        for (var item : cart.entrySet()) {
            item.getKey().validateStock(item.getValue());
        }
        String id = String.format("DH%03d", nextOrderNumber++);
        Order order = new Order(id, cart);
        for (var item : cart.entrySet()) {
            item.getKey().decreaseStock(item.getValue());
        }
        orders.put(id, order);
        return order;
    }
    public Map<String, Order> getOrders() {
        return orders;
    }
    public int getNextOrderNumber() {
        return nextOrderNumber;
    }
    public Order findByID(String id){
        Order order = orders.get(id);
        if(order == null){
            throw new IllegalArgumentException("Don hang khong ton tai!");
        }
        return order;
    }
    public void cancelOrder(String id){
        Order order = findByID(id);
        order.cancel();
    }
    public List<Order> findAll(){
        return new ArrayList<>(orders.values());
    }
}
