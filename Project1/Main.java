package Project1;

import java.util.Map;
import java.util.LinkedHashMap;

public class Main {
    public static Order placeOrder(Map<Product, Integer> cart) {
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

    public static void main(String[] args) {
        Product mouse = new Product("Chuot khong day", 10);
        Product keyboard = new Product("Aula F75 PRO", 1);
        Map<Product, Integer> cart = new LinkedHashMap<>();
        cart.put(keyboard, 3);
        cart.put(mouse, 2);

        Order order = placeOrder(cart);
        cart.clear();

        System.out.println("Sau khi mua: " + mouse.getStock() + ", " + keyboard.getStock());

        order.cancel();
        System.out.println("Sau khi huy: " + mouse.getStock() + ", " + keyboard.getStock());

        try {
            placeOrder(cart);
            order.cancel();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Ton cuoi: " + mouse.getStock() + ", " + keyboard.getStock());
    }

}
