package Backend;
import java.util.Map;
import java.util.LinkedHashMap;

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
        for (var item : cart.entrySet()) {
            item.getKey().decreaseStock(item.getValue());
        }
        return new Order(cart);
    }
}
