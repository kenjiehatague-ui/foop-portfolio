import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String item = input.nextLine();
        double price = input.nextDouble();
        double amount = input.nextDouble();
        double saved = 0;
        int week = 0;
        while (saved < price){
            week++;
            saved += amount;
            System.out.printf("Week %d: P%.2f%n", week, saved);
        }
        double extra = saved - price;
        System.out.printf("Item: %s%nWeeks Needed: %d%nExtra Money: P%.2f", item, week, extra);
    }
}