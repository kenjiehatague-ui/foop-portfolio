import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int mealNumber = input.nextInt();
        int quantity = input.nextInt();
        double price;
        String meal = "meal";
        switch (mealNumber) {
            case 1:
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3:
                meal = "Pancit Canton";
                price = 45.00;
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default:
                meal = "Invalid";
                price = 0;
        }
        double total = price * quantity;
        
        if(meal == "Invalid"){
            System.out.println("Invalid meal number.");
        }
        else {
        System.out.printf("Meal: %s%nPrice: P%.2f%nQuantity: %d%nTotal: P%.2f", meal, price, quantity, total);
        }

    }
}