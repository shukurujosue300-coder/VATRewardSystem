import java.util.Scanner;
import rw.rra.vatreward.application.console.*;
import rw.rra.vatreward.service.reward.calculation.*;
public class App {
    public static void main(String[] args) throws Exception {
        Main main = new Main();
        RewardCalculator calculator = new RewardCalculator();
        Messages messages = new Messages();
         Scanner sc = new Scanner(System.in);
         int choice;
         int key;
         int value;
         int langChoice;
        while (true) {
             System.out.println("Select language: ");
            System.out.println("1. Kinyarwanda");
            System.out.println("2. English");
            System.out.println("3. French");
            langChoice = sc.nextInt();
            switch (langChoice) {
                case 1: 
            String greeting = messages.get("greeting", langChoice - 1);
            System.out.println(greeting + "! " + messages.get("lang", String[langChoice - 1]));
                  
                    
                    break;
                default:
                    throw new AssertionError();
            }
           
            if (langChoice < 1 || langChoice > 3) {
                System.out.println("Invalid choice. Please try again.");
                continue;
            }
            String greeting = messages.get("greeting", langChoice - 1);
            System.out.println(greeting + "! " + messages.get("lang", langChoice - 1));
            break;
        }

       
        System.out.println("Enter your amount: ");
        double amount = sc.nextDouble();
        double vatRate = 0.18; 
        System.out.println("VAT: " + calculator.calculateVat(amount, vatRate));
        System.out.println("Reward: " + calculator.calculateReward(amount, 0.1));
            
        
    }
}
