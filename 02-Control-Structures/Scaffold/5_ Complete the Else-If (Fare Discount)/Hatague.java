import java.util.Scanner;
public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        char type = input.nextLine().charAt(0);
        double discount = 0;
        String passenger = "Regular";
        if(type == 'C' || type == 'S' || type == 'P'){
            discount = 0.20;
            if(type == 'C'){
                passenger = "Senior Citizen";
            } else if(type == 'S'){
                passenger = "Student";
            } else{
                passenger = "PWD";
            }
        }
        double fare = 13.0 - (13 * discount);
        System.out.printf("Passenger: %s%nFare: P%.2f%n", passenger, fare);
    }
}