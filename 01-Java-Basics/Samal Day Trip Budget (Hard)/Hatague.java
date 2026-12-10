import java.util.Scanner;

public class Hatague{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String leaderName = input.nextLine();
        int groupSize = input.nextInt();
        int travelTotal = input.nextInt();
        double budgetPerMember = input.nextDouble();
        final double FARE = 60.00;
        double totalFare = FARE * groupSize;
        final double ENTRANCE = 150.00;
        double totalEntrance = ENTRANCE * groupSize;
        final double COTTAGE = 1500;
        double total = totalFare + totalEntrance + COTTAGE;
        double perPerson = total / groupSize;
        int travelHr = travelTotal / 60;
        int travelMinute = travelTotal % 60;
        boolean isBudget = perPerson <= budgetPerMember;
        System.out.printf("Day Trip to \"Island Garden City of Samal\"%nLeader: %s%nGroup Size: %d%n%-14s%12s%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%nTravel Time: %d hr %d min%nWithin Budget: %b", leaderName, groupSize, "Item", "Amount (P)", "Boat Fare", totalFare, "Entrance Fee", totalEntrance, "Cottage", COTTAGE, "Total", total, "Per Person", perPerson, travelHr, travelMinute, isBudget);
        
    }
}