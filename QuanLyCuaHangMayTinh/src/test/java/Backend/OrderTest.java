package Backend;

import java.util.LinkedHashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderTest {

    @Test
    void thieuBanPhimThiTonKhoCuaCaHaiSanPhamGiuNguyen() {
        // 1. Chuẩn bị kho và giỏ hàng
        Product mouse = new Product("Chuot", 10);
        Product keyboard = new Product("Aula F75 PRO", 1);
        OrderService orderService = new OrderService();
        Map<Product, Integer> cart = new LinkedHashMap<>();
        cart.put(mouse, 2);
        cart.put(keyboard, 3);

        // 2. Đặt hàng và kiểm tra lỗi
        assertThrows(
                InsufficientStockException.class,
                () -> orderService.placeOrder(cart));

        // 3. Kiểm tra số tồn sau lần đặt hàng thất bại
        assertEquals(10, mouse.getStock());
        assertEquals(1, keyboard.getStock());
    }

    @Test
    void huyDonHaiLanChiHoanKhoMotLan() {
        Product mouse = new Product("Chuot", 10);
        Map<Product, Integer> cart = new LinkedHashMap<>();
        cart.put(mouse, 2);

        OrderService orderService = new OrderService();
        Order order = orderService.placeOrder(cart);

        String orderID = order.getId();

        orderService.cancelOrder(orderID);
        assertEquals(10, mouse.getStock());

        assertThrows(IllegalStateException.class, () -> orderService.cancelOrder(orderID));

        assertEquals(10, mouse.getStock());

    }

    @Test
    void huyDonSauKhiMuaHetHangThiHoanDuTonKho() {
        Product mouse = new Product("Chuot", 10);
        OrderService orderService = new OrderService();

        Map<Product, Integer> cart = new LinkedHashMap<>();
        cart.put(mouse, 10);

        Order order = orderService.placeOrder(cart);
        assertEquals(0, mouse.getStock());

        orderService.cancelOrder(order.getId());

        assertEquals(10, mouse.getStock());
        assertEquals(true, order.isCancelled());
    }
}