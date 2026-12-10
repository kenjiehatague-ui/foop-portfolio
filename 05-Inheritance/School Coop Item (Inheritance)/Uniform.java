public class Uniform extends CoopItem{
    private String size;
    Uniform(String name, double price, String size){
        super(name, price);
        this.size = size;
    }
    public String getSize(){
        return size;
    }
    public void setSize(String size){
        if (!"S".equals(size) && !"L".equals(size) && !"M".equals(size) && !"XL".equals(size)){
            System.out.printf("Invalid size: %s. Only S, M, L, or XL is allowed.%n", size);
        } else{
            this.size = size;
        }
    }
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.printf("Size: %s%n", size);
    }
}