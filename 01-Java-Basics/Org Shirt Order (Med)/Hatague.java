import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
        int shirts = input.nextInt();
        input.nextLine();
        String name = input.nextLine();
        String size = input.nextLine();
        double amountPaid = input.nextDouble();
        int packs5 = shirts / 5;
        int looseShirts = shirts % 5;
        final double PRICE = 285.00;
        double totalCost = PRICE * shirts;
        double leftToPay = totalCost - amountPaid;
        int percentPaid = (int) (amountPaid / totalCost * 100);
        boolean isPaid =  amountPaid >= totalCost;
        
        System.out.printf("Buyer: %s%nSize: %.1s%nShirts: %s%nPacks of 5: %d%nLoose Shirts: %d%nTotal Cost: P%.2f%nAmount Paid: P%.2f%nBalance: P%.2f%nPercent Paid: %d%s%nFully Paid: %b", name, size, shirts, packs5, looseShirts, totalCost, amountPaid, leftToPay, percentPaid, "%", isPaid);
        
    }
}