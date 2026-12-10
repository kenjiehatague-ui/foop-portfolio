import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int rows = input.nextInt();
        int columns = input.nextInt();
        int seat = 0;
        for(int row = 1; row<= rows; row++){
            System.out.printf("Row %d: ", row);
            for(int column = 1; column <= columns; column++){
                seat += 1;
                System.out.printf("%4d ", seat);
            System.out.println();
            }
        }
        System.out.printf("Total Seats: %d", seat);
    }
}