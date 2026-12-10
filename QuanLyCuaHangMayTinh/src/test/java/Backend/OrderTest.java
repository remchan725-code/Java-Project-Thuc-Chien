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
            () -> orderService.placeOrder(cart)
        );
        
        // 3. Kiểm tra số tồn sau lần đặt hàng thất bại
        assertEquals(10, mouse.getStock());
        assertEquals(1, keyboard.getStock());
    }
    @Test
    void huyDonHaiLanChiHoanKhoMotLan() {
    Product mouse = new Product("Chuot", 10);
    Map<Product, Integer> cart = new LinkedHashMap<>();
    cart.put(mouse, 2);

    Order order = Main.placeOrder(cart);
    assertEquals(8, mouse.getStock());

    order.cancel();
    assertEquals(10, mouse.getStock());

    assertThrows(IllegalStateException.class, () -> order.cancel());
    assertEquals(10, mouse.getStock());
}
}