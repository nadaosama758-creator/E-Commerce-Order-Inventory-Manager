public class Product implements Comparable{
    private final int productId;
    private String name;
    private Double price;
    private String category;
    private int stockQuantity;

    public Product(int id, String name, double price, String category, int stockQuantity) {
        this.productId = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.stockQuantity = stockQuantity;
    }

    public int getId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    @Override
    public String toString() {
        return "Product { \n" +
                "Id = " + productId +"\n"+
                "Name = '" + name + '\'' +"\n"+
                "Price = " + price +"\n"+
                "Category = '" + category + '\'' +"\n"+
                "Stock Quantity = " + stockQuantity +"\n"+
                '}';
    }

    @Override
    public int compareTo(Object o) {
        Product product=(Product) o;
        return this.price.compareTo(product.getPrice());
    }
}

