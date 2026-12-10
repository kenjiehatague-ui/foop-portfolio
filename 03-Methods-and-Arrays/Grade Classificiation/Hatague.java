import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int passed = 0;
        int failed = 0;
        int numberGrades = input.nextInt();
        int[] grades = new int[numberGrades];
        for (int i = 0; i < numberGrades; i++){
            grades[i] = input.nextInt();
            if (grades[i] >= 75){
                passed+= 1;
            }
            else{
                failed+= 1;
            }
        }
        System.out.printf("Results:%nPass: %d%nFail: %d%n", passed, failed);
    }
}