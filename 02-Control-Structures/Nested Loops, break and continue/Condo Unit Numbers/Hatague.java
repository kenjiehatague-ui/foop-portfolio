import java.util.Scanner;
public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int floorStart = input.nextInt();
        int floorEnd = input.nextInt();
        int howMany = input.nextInt();
        int unitAmount = 0;
        while (floorStart <= floorEnd){
            if (floorStart != 13){
                int startingUnit = floorStart * 100;
                System.out.printf("Floor %d:", floorStart);
                for (int i = 1; i <= howMany; i++){
                    startingUnit += 1;
                    System.out.printf(" %1d", startingUnit);
                    unitAmount++;
                }
                System.out.println();
            }
            floorStart++;
        }
        System.out.printf("Total Units: %d", unitAmount);
    }
}