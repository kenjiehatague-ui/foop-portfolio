import java.util.Scanner;
public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double balance = input.nextDouble();
        while (true){
            String choice = input.next();
            switch (choice){
                case "1":
                    // cash in
                    double amount = input.nextDouble();
                    balance = amount + balance;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", amount, balance);
                    break;
                case "2":
                    // payment
                    amount = input.nextDouble();
                    if (balance >= amount){
                        balance-= amount;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", amount, balance);
                    }
                    else{
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                case "3":
                    // view balance
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case "4":
                    System.out.printf("Thank you!%nFinal Balance: P%.2f", balance);
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice.");
                    
            }
        }
    }
}