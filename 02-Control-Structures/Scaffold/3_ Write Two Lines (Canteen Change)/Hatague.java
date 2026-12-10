import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double price = input.nextDouble();
        double amount = input.nextDouble();
        double cash =  input.nextDouble();
        
        double total =  price * amount;
        double change = cash - total;
        System.out.printf("Total P%.2f%nCash: P%.2f%nChange: P%.2f", total, cash, change);
    }
}