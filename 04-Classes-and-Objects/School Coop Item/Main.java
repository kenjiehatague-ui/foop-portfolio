import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double price = input.nextDouble();
        int stock = input.nextInt();
        CoopItem item = new CoopItem(name, price, stock);
        item.showInfo();
        price = input.nextDouble();
        item.setPrice(price);
        System.out.println("After price update:");
        item.showInfo();
    }
}