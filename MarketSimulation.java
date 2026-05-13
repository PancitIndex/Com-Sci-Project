import java.util.ArrayList;
import java.util.Scanner;

public class MarketSimulation 
{
    
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        
        ArrayList<MarketItem> market = new ArrayList<>();
        
        market.add(new MarketItem("Arasaka", 100.00, 0.10));
        market.add(new MarketItem("ABA", 75.00, 0.07));
        market.add(new MarketItem("Costco", 50.00, 0.05));
        
        System.out.print("How many days should the simulation run? ");
        int days = input.nextInt();
        
        for (int i = 1; i <= days; i++) 
        {
            System.out.println("\n--- Day " + i + " ---");
            
            for (MarketItem item : market) 
            {
                item.updatePrice();
                
                System.out.printf("%s: $%.2f%n",
                item.getName(),
                item.getPrice());
            }
        }
                
    input.close();
    }
}
