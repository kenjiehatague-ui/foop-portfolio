import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        int grade = input.nextInt();
        
        System.out.printf("Name: %s%nGrade: %d%n", name, grade);
        if (grade >= 75){
            System.out.println("Remarks: Passed");
        }
        else {
            System.out.println("Remarks: Failed");
        }
    }
}