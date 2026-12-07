package Project1;

public class Product {
    private final String name;
    private int stock;

    public Product(String name, int initialStock) {
        if (initialStock < 0) {
            throw new IllegalArgumentException("Ton kho ban dau phai lon hon 0!");
        }
        this.name = name;
        this.stock = initialStock;
    }

    public String getName() {
        return name;
    }

    public int getStock() {
        return stock;
    }

    public void decreaseStock(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("So luong lay ra phai lon hon 0");
        }
        if (quantity > stock) {
            throw new IllegalArgumentException("So luong trong kho khong du, " + name + " chi con " + stock);
        }
        stock -= quantity;
    }

    public void increaseStock(int quantity) {
        validateStock(quantity);
        stock += quantity;
    }

    public void validateStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("So luong mua phai lon hon 0");
        }

        if (quantity > stock) {
            throw new InsufficientStockException(
                    name + " chi con " + stock + " san pham");
        }
    }
}
