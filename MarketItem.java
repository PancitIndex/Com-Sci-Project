public class MarketItem {
    private String name;
    private double price;
    private double volatility;
    
    public MarketItem(String name, double startPrice, double vol) {
        this.name = name;
        this.price = startPrice;
        this.volatility = vol;
    }
    
    public void updatePrice() 
    {
        double changePercent = (Math.random() * 2 - 1) * volatility;
        
        price = price + (price * changePercent);
        
        if (price < 0.01) {
            price = 0.01;
        }
    }
    
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
}
