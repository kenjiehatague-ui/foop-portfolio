import java.util.Scanner;
public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        int sets = input.nextInt();
        int reps = input.nextInt();
        int total = 0;
        System.out.printf("Exercise: %s%n", name);
        for (int i = 1; i <= sets; i++){
            System.out.printf("Set %d:", i);
            for (int k = 1; k <= reps; k++){
                System.out.printf(" %d", k);
                total += 1;
            }
            System.out.println();
        }
        System.out.printf("Total Reps: %d", total);
    }
}