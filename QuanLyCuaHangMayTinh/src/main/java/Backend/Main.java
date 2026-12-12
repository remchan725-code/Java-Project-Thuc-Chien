package Backend;

import java.util.Map;
import java.util.Scanner;
import java.util.LinkedHashMap;

public class Main {

    public static void printOrders(OrderService orderService) {
        var orders = orderService.findAll();//lay danh sach don hang

        if (orders.isEmpty()) {
            System.out.println("Chua co don hang");
            return;
        }

        for (Order order : orders) {
            String status = "Dang hoat dong";

            if (order.isCancelled()) {
                status = "Da huy";
            }

            System.out.println(order.getId() + " - " + status);
        }
    }

    public static void main(String[] args) {
        Product mouse = new Product("Chuot", 10);
        Product keyboard = new Product("Ban phim", 5);

        OrderService orderService = new OrderService();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== QUAN LY DON HANG ===");
                System.out.println("1. Dat hang");
                System.out.println("2. Xem danh sach don");
                System.out.println("3. Huy don hang");
                System.out.println("4. Xem ton kho");
                System.out.println("0. Thoat");
                System.out.print("Chon chuc nang: ");

                if (!scanner.hasNextLine()) {
                    return;
                }

                String choice = scanner.nextLine().trim();

                try {
                    switch (choice) {
                        case "1" -> {
                            System.out.print("Nhap so luong mua chuot: ");
                            if (!scanner.hasNextLine()) {
                                return;
                            }
                            int mouseQuantity = Integer.parseInt(
                                    scanner.nextLine().trim());

                            System.out.print("Nhap so luong ban phim: ");
                            if (!scanner.hasNextLine())
                                return;
                            int keyboardQuantity = Integer.parseInt(
                                    scanner.nextLine().trim());  

                            if (mouseQuantity < 0 || keyboardQuantity < 0) {
                                throw new IllegalArgumentException(
                                        "So luong khong hop le");
                            }
                            Map<Product, Integer> cart = new LinkedHashMap<>();
                            
                            if (mouseQuantity > 0) {
                                cart.put(mouse, mouseQuantity);
                            }
                            if (keyboardQuantity > 0) {
                                cart.put(keyboard, keyboardQuantity);
                            }

                            Order order = orderService.placeOrder(cart);
                            System.out.println("Da tao don: " + order.getId());
                        }

                        case "2" -> printOrders(orderService);

                        case "3" -> {
                            System.out.print("Nhap ma don can huy: ");
                            if (!scanner.hasNextLine()) {
                                return;
                            }

                            String orderId = scanner.nextLine().trim();
                            orderService.cancelOrder(orderId);
                            System.out.println("Da huy don: " + orderId);
                        }

                        case "4" ->
                            System.out.println("Ton chuot: " + mouse.getStock());
                        
                        case "5" ->
                            System.out.println("Ton ban phim: " + keyboard.getStock());

                        case "0" -> {
                            System.out.println("Da thoat chuong trinh");
                            return;
                        }

                        default ->
                            System.out.println("Lua chon khong hop le");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Vui long nhap so nguyen hop le");
                } catch (
                        InsufficientStockException
                        | IllegalArgumentException
                        | IllegalStateException e) {
                    System.out.println("Thao tac that bai: " + e.getMessage());
                }
            }
        }
    }
}
