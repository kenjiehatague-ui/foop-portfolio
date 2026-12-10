import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double Weight = input.nextDouble();
        double Height = input.nextDouble() / 100;
        double bmi = Weight / (Height * Height);
        boolean normal = bmi >= 18.5 && bmi <25;
        System.out.printf("Name: %s%nWeight: %.2f kg%nHeight: %.2f m%nBMI: %.2f%nNormal BMI: %b", name, Weight, Height, bmi, normal);
    }
}