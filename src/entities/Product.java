package entities;

public class Product {
    public String name;
    public double price;
    public int quantity;

    public double totalValueInStock(){
        return price*quantity;
    }
    public void addProducts(int amount){
        this.quantity += amount;
    }
    public void removeProducts(int amount){
        this.quantity -= amount;
    }
    public String toString(){
        return name
                + " - $ "
                + String.format("%.2f", price)
                + " - "
                + quantity
                + "units, Total: $ "
                + String.format("%.2f", totalValueInStock());
    }
}