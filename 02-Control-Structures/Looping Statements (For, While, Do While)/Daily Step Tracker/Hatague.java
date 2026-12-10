import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        int steps = 0;
        int total = 0;
        int goal = 0;
        for(int day = 1; day <= days; day++){
            steps = input.nextInt();
            total += steps;
            if (steps >= 10000){
                goal++;
            }
            System.out.printf("Day %d: %d steps%n", day, steps);
        }
        double avg = (double) total / days;
        System.out.printf("Total Steps: %d%nAverage Steps: %.2f%nDays Goal Reached: %d", total, avg, goal);
    }
}