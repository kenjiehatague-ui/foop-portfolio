public class CoopItem{
    
    private String name;
    private double price;
    private int stock;
    
    CoopItem(){
        
    }
    
    CoopItem(String name, double price, int stock){
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
    public int getStock(){
        return stock;
    }
    
    public void setPrice(double price){
        if (price > 0){
            this.price = price;
        }
    }
    
    public void showInfo(){
        System.out.printf("Item: %s%nPrice P%.2f%nStock: %d%n", name, price, stock);
    }
    
}