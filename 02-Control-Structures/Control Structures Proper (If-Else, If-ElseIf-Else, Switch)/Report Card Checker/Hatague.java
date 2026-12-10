import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double q1 = input.nextDouble();
        double q2 = input.nextDouble();
        double q3 = input.nextDouble();
        double q4 = input.nextDouble();
        double grade = (q1 + q2 + q3 + q4) / 4.0;
        
        String descriptor = "Did Not Meet Expectations";
        String remarks = "Failed";
        String honor = "None";
        
        if (grade >= 90){
            descriptor = "Outstanding";
        } else if (grade < 75){
            descriptor = "Did Not Meet Expectations";
        } else if (grade < 80){
            descriptor = "Fairly Satisfactory";
        } else if (grade < 85){
            descriptor = "Satisfactory";
        } else if (grade < 90){
            descriptor = "Very Satisfactory";
        }
        
        if (grade >= 75){
            remarks = "Passed";
        }
        
        if (grade >= 98){
            honor = "With Highest Honors";
        } else if (grade < 90){
            honor = "None";
        } else if (grade < 95){
            honor = "With Honors";
        } else if (grade < 98){
            honor = "With High Honors";
        }
        
        System.out.printf("Name: %s%nAverage: %.2f%nDescriptor: %s%nRemarks: %s%nHonor: %s", name, grade, descriptor, remarks, honor);
    }
}