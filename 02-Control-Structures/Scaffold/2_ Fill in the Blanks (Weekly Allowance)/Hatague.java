import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double weekly = input.nextDouble();
        double daily = weekly / 5;
        System.out.printf("Name: %s%nWeekly Allowance: P%.2f%nDaily Allowance: P%.2f", name, weekly, daily);
    }
}

