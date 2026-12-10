import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double ww = input.nextDouble();
        double pt = input.nextDouble();
        double exam = 0;
        double beforeExam = 0.20 * ww + 0.50 * pt + 0.30 * exam;
        final double PASSING = 75;
        double gradeLeft = PASSING - beforeExam;
        double examNeeded = gradeLeft / 0.30;
        double highestGrade = beforeExam + 30;
        
        System.out.printf("Name: %s%n Written Work: %.2f%n Performance Task: %.2f%n Grade Before Exam: %.2f%n Exam Score Needed: %.2f%n Highest Possible Grade: %.2f%n", name, ww, pt, beforeExam, examNeeded, highestGrade);
    }
}