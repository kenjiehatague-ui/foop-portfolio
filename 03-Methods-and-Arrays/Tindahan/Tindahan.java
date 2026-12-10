import java.util.Scanner;
public class Tindahan{
    public static void menu(){
         System.out.printf("Hello! Welcome to Tindahan! What would you like to do?%n(1) Enter Transaction%n(2) View Current Sales%n(3) Reset Counter%n(4) End Program%n");
    }
    public static void resetCounter(double totalSales){
        totalSales = 0; // resets the sales counter to 0
    }
    public static void addToTotal(double totalSales, double transactSales){
        totalSales += transactSales; // adds the sales of the current transaction to the total sales counter
    }
    public static double receiveTransaction(double price, int quantity, double sale, Scanner input){
        System.out.println("Enter Price of Item: "); // Inputting Price of item
        price = input.nextDouble();
        System.out.println("Enter Quantity of Item: "); // How many of that item
        quantity = input.nextInt();
        sale = price * quantity; // Calculate the total sale for that item
        return sale;
    }
    public static void paymentSection(){
        
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double transactSales = 0; // to initialize the sales counter for the current transaction
        double totalSales = 0; // To initialize the total sales counter
        while (true){ // a while true loop so that the program keeps repeating until the user chooses to end it
            menu(); // calls the menu method to display the options to the user
            String choice = input.next(); // it is input.next instead of input.nextLine because it expects just one character/word in the input instead of a whole phrase/sentence.
            switch (choice) { // a switch statement to handle various inputs and decide which code to execute based on the input
                case "1":
                    // Handle the Transaction
                    transactSales = 0; // to reset the counter to zero per transaction
                    while (true) { // a while true loop so that it keeps repeating until the code calls a break
                        double sale = receiveTransaction(0, 0, 0, input); // calls the method that receives the inputs
                        if (sale < 0) { // Check if the sale is negative, which is invalid
                            System.out.println("Invalid input try again");
                            sale = 0; // does not count invalid sales towards the total
                        }
                        else{
                            System.out.println("Would you like to add another item? (y/n)"); // Ask if the user wants to add another item
                            transactSales += sale; // Calculates the total sales by adding the current sale to the total
                            String addAnother = input.next(); //if the user wants to add another item, it will loop back to the beginning of the while loop
                            if (addAnother.equals("n")) {
                                break; // if the user does not want to add another item, it will end the while loop and move on to the next loop which is the payment section
                            }
                            else if(!addAnother.equals("n") && !addAnother.equals("y")) { // if the user inputs something other than y or n, it will ask the user to input again
                                System.out.println("Invalid input. Will default to adding another item.");
                            }
                        }
                    }
                    while (true) { // the start of the payment section which is also a while loop so that we can keep asking for the payment if it's invalid
                        System.out.println("Enter Payment Amount: "); // asks the user to input the payment amount
                        double cash = input.nextDouble();
                        if (cash > transactSales) { // if the payment is bigger than the total price of the items bought, it will subtract the price from the cash to calculate the change
                            double change = cash - transactSales;
                            System.out.printf("Your change is: P%.2f%n", change);
                            addToTotal(totalSales, transactSales); // calls the method that adds the sales of the transaction to the total counter
                            break; // a break statement to end the while loop if the payment is valid
                        } else if (cash < transactSales) {
                            System.out.println("Insufficient payment. Please enter a valid amount."); // no break statement so it will ask for the payment again if the payment is invalid
                        } else {
                            System.out.println("Exact payment received. Thank you!");
                            addToTotal(totalSales, transactSales); // calls the method that adds the sales of the transaction to the total counter
                            break; // a break statement to end the while loop if the payment is valid
                        }
                    }

                    break; // a break statement to bring the user back to the main menu
                case "2":
                    // Show current sales
                    System.out.printf("Current Sales: P%.2f%n", totalSales);
                    break;  // a break statement to bring the user back to the main menu
                case "3":
                    resetCounter(totalSales); // calls the method that resets the sale counter
                    System.out.println("Counter has been reset.");
                    break;  // a break statement to bring the user back to the main menu
                case "4":
                    // End program
                    System.out.println("Thank you for using Tindahan!");
                    System.exit(0); // exits the program
                default:
                    System.out.println("Invalid choice. Please try again."); // Displays an error message if the input does not belong to the choices.
            }
        }
    }
}