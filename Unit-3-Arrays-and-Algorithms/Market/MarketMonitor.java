package Market;
public class MarketMonitor {
    private double currentPrice; 
    private double tickChange; 
    private double highestPrice; 
    private double lowestPrice; 
    private int totalTicks; 
    private double priceSum; 

    public MarketMonitor(){
        totalTicks=0;
        currentPrice=0;
        tickChange=0;
        highestPrice=0;
        lowestPrice=0;
        priceSum=0;
    }

    public double getAveragePrice(){
        return priceSum / totalTicks; 
    }

    public void processTick(double price){
        if (totalTicks==0){
            tickChange=0;
            highestPrice = price; 
            lowestPrice = price; 
        }else{
            tickChange=price-currentPrice; 
            if (price > highestPrice) {
                highestPrice = price;
            }else{
                lowestPrice = price; 
            }
        }
        currentPrice=price; 
        priceSum += price; 
        totalTicks++; 
        
    }
    public String toString()
    {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }

}