public class ntn14 {
    public static void main(String[] args) {

        Product product = new Product("Laptop", "A12345", 350000.0);

        System.out.println("Product Name: " + product.getProductName());
        System.out.println("Product Code: " + product.getProductCode());
        System.out.println("Original Price: " + product.getPrice() + " KZT");

        product.applyDiscount(15);

        System.out.println("Price after 15% discount: " + product.getPrice() + " KZT");
    }
}

class Product {
    private String productName;
    private String productCode;
    private double price;
    
    public Product(String productName, String productCode, double price) {
        this.productName = productName;
        this.productCode = productCode;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void applyDiscount(double percentage) {
        if (percentage > 0 && percentage <= 100) {
            double discountAmount = price * (percentage / 100);
            price -= discountAmount;
            System.out.println("Discount of " + percentage + "% applied successfully!");
        } else {
            System.out.println("Invalid discount percentage!");
        }
    }
}