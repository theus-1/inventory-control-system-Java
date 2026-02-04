public class Produto {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Produto(int id, String name, double price, int quantity) {
        if (price < 0 || quantity < 0) {
            throw new IllegalArgumentException("Preço e quantidade não podem ser negativos.");
        }
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa.");
        }
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Produto: " + name +
                " | Preço: R$ " + price +
                " | Quantidade: " + quantity;
    }
}
