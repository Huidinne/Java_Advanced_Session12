package BTTH;

import java.math.BigDecimal;

public class Medicine {
    private final int id;
    private final String name;
    private final BigDecimal price;
    private final int stock;

    public Medicine(int id, String name, BigDecimal price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }
}
