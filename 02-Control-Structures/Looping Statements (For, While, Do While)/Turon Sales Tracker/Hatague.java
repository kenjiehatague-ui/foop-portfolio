import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        final int SELLOUT = 120;
        final double PRICE = 15.00;
        int pieces = 0;
        int total = 0;
        int soldOut = 0;
        for (int day = 1; day <= days; day++){
            pieces = input.nextInt();
            total+= pieces;
            if (pieces >= SELLOUT){
                soldOut++;
            }
            System.out.printf("Day %d: %d pieces%n", day, pieces);
        }
        double sales = total * PRICE;
        double avg = (double) total / days;
        
        System.out.printf("Total Pieces: %d%nTotal Sales: P%.2f%nAverage per Day: %.2f%nSold-Out Days: %d", total, sales, avg, soldOut);
    }
}