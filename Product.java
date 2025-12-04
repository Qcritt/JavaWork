public class Product {
    private String code; //the products code
    private double price; //price of the product
    private int count; //count of product inventory


    public Product( String code, double price, int count) {
        this.code = " ";
        this.price = 0.0;
        this.count = 0;
    }

    public void setCode(String code) {
        this.code = code;   
    }

    public String getCode() {
        return this.code;
    }

    public void setPrice(double p) {
        this.price = p;
    }

    public double getPrice() {
        return this.price;
    }

    public void setCount(int num) {
        this.count = num;
    }

    public int getCount() {
        return this.count;
    }

    public void addInventory(int amt) {
        this.count += amt;
    }

    public void sellInventory(int amt) {
        this.count -= amt;
    }

    public boolean costsMoreThan(Product other) {
        if (this.price > other.price) {
            return true;
        }
        else {
            return false;
        }
    }
}
