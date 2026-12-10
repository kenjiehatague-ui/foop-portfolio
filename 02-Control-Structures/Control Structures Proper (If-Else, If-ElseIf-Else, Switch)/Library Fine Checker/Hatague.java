import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String borrower = input.nextLine();
        char type = input.next().charAt(0);
        int days = input.nextInt();
        double ratePerDay = 1.0;
        if (type == 'R') {
             ratePerDay = 20.00;
        }
        else if (type == 'F') {
            ratePerDay = 10.00;
        }
        else {
             ratePerDay = 5.00;
        }
        
        double fine = ratePerDay * days;
        String borrowing = "Allowed";
        if (fine >= 100){
            borrowing = "Suspended";
        }
        
        System.out.printf("Borrower: %s%nDays Overdue: %d%nFine: P%.2f%nBorrowing: %s", borrower, days, fine, borrowing);
    
    }
}